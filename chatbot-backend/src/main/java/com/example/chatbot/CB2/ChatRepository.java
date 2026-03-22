package com.example.chatbot.CB2;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatRepository extends JpaRepository<ChatHistory,Long>{

    List<ChatHistory> findByUsers(Users users);

    @Transactional
    void deleteByUsers(Users users);
}
