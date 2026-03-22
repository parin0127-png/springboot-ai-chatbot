package com.example.chatbot.CB2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/chat")
public class Controller {

    @Autowired
    private ChatService chatService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/send")
    public ResponseEntity<String> chat(@RequestBody ChatRequest request) throws Exception{
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Users users = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Username Not found !"));
        String response = chatService.Chat(
                request.getChoice(),
                request.getMessage(),
                users);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/reset")
    public ResponseEntity<String> reset(@RequestBody ChatRequest request) throws Exception{
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Users users = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Username Not found !"));
        chatService.resetChat(users);
        return ResponseEntity.ok("Cleared !");
    }
}
