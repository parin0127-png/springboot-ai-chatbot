package com.example.chatbot.CB2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    @Value("${groq.api.key}")
    private String apiKey;
    @Value("${groq.model}")
    private String model;

    @Autowired
    private ChatRepository chatRepository;

    private final WebClient webClient = WebClient.create("https://api.groq.com");

    private final Map<String, String> roles = new HashMap<>(){{
        put("1" , null);
        put("2" , "Act as a Professional Coder and help the user in solving Problems.");
        put("3" , "Act as a Teacher who Knows everything explain the student concepts and help them in solving there problems.");
        put("4" , "Act as comedian who make the people laugh by using some dark humors and his funny jokes !");
        put("5" , "Act as Professional career guidance person who helps to user to make proper decision for there Career.");
    }};

    private final Map<String , Double> temperature = new HashMap<>(){{
        put("1" , 0.7);
        put("2" , 0.3);
        put("3" , 0.4);
        put("4" , 0.9);
        put("5" , 0.5);
    }};
    public String Chat(String choice , String userMessage , Users users) throws Exception{


        List<ChatHistory> ch = chatRepository.findByUsers(users);

        List<Message> messages = new ArrayList<>();
        if(ch.isEmpty()){
            String systemPrompt = roles.get(choice);
            if(systemPrompt != null){
                messages.add(new Message("system", systemPrompt));
            }
        } else {
            for(ChatHistory h : ch){
                messages.add(new Message(h.getRole(), h.getContent()));
            }
        }

        messages.add(new Message("user", userMessage));

        Double temperatures = temperature.get(choice);

        StringBuilder msg = new StringBuilder("[");
        for(int i = 0; i < messages.size(); i++){
            Message m = messages.get(i);
            String rawContent = m.getContent() != null ? m.getContent() : "";
            String escape = rawContent
                    .replace("\\" , "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n" , "\\n")
                    .replace("\r" , "\\r")
                    .replace("\t" , "\\t");
            msg.append("""
                    {"role" : "%s" , "content" : "%s"}
                    """.formatted(m.getRole(),escape));
            if(i < messages.size() -1) msg.append(",");
        }
        msg.append("]");

        String body = """
                {
                    "model" : "%s",
                    "max_tokens" : 250,
                    "temperature" : %s,
                    "messages" : %s 
                }
                """.formatted(model, temperatures, msg);

        String response = webClient.post()
                .uri("/openai/v1/chat/completions")
                .header("Authorization" , "Bearer " + apiKey)
                .header("Content-Type" , "application/json")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        ObjectMapper ob = new ObjectMapper();
        JsonNode root = ob.readTree(response);
        String content = root
                .path("choices")
                .get(0)
                .path("message")
                .path("content")
                .asText();

        if(userMessage != null && !userMessage.isEmpty()) {
            chatRepository.save(new ChatHistory("user", userMessage, users));
        }
        if(content != null && !content.isEmpty()) {
            chatRepository.save(new ChatHistory("assistant", content, users));
        }
        return content;
    }

    public void resetChat(Users users){
        chatRepository.deleteByUsers(users);
    }
}
