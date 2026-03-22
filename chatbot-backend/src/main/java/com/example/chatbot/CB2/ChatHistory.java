package com.example.chatbot.CB2;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@Table(name = "chat_History")
public class ChatHistory{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String role;

    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne
    @JoinColumn(name = "users_id")
    private Users users;

    public ChatHistory(String role, String content, Users users){
        this.role = role;
        this.content = content;
        this.users = users;
    }
}