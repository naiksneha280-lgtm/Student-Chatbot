package com.intellibot.repository;

import com.intellibot.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findBySessionIdOrderByTimestampAsc(String sessionId);

    List<ChatMessage> findBySessionIdAndCategoryOrderByTimestampAsc(String sessionId, String category);

    void deleteBySessionId(String sessionId);

    void deleteBySessionIdAndCategory(String sessionId, String category);
}
