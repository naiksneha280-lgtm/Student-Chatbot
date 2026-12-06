package com.intellibot.model;

/**
 * Data Transfer Object for incoming chat request payload from frontend.
 * Supports dedicated language/category rooms.
 */
public class ChatRequest {

    private String message;
    private String sessionId;
    private String category; // e.g. "Java Programming", "Python Programming", "ALL"

    public ChatRequest() {
    }

    public ChatRequest(String message, String sessionId, String category) {
        this.message = message;
        this.sessionId = sessionId;
        this.category = category;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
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
}
