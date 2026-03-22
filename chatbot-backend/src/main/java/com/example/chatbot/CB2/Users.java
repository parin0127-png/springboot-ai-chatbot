package com.example.chatbot.CB2;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Limit;

import java.util.List;

@Data
@Entity
@Table(name = "users")
@NoArgsConstructor
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;

    @OneToMany(mappedBy = "users" , cascade = CascadeType.ALL)
    private List<ChatHistory> ch;

    public Users(String username, String password){
        this.username = username;
        this.password = password;
    }
}
