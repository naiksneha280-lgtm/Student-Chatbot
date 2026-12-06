package com.intellibot.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entity to persist chat history and analytics in MySQL.
 * Includes category tracking for language-specific chat rooms and history filtering.
 */
@Entity
@Table(name = "chat_messages")
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String sessionId;

    @Column(length = 100)
    private String category; // e.g. "Java Programming", "Python Programming", "ALL"

    @Column(nullable = false, length = 20)
    private String sender; // "USER" or "BOT"

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(length = 100)
    private String detectedIntent;

    private Double confidence;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    public ChatMessage() {
        this.timestamp = LocalDateTime.now();
    }

    public ChatMessage(String sessionId, String category, String sender, String message, String detectedIntent, Double confidence) {
        this.sessionId = sessionId;
        this.category = (category != null && !category.trim().isEmpty()) ? category.trim() : "ALL";
        this.sender = sender;
        this.message = message;
        this.detectedIntent = detectedIntent;
        this.confidence = confidence;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDetectedIntent() {
        return detectedIntent;
    }

    public void setDetectedIntent(String detectedIntent) {
        this.detectedIntent = detectedIntent;
    }

    public Double getConfidence() {
        return confidence;
    }

    public void setConfidence(Double confidence) {
        this.confidence = confidence;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
