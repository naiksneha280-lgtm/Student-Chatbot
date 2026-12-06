package com.intellibot.controller;

import com.intellibot.model.ChatMessage;
import com.intellibot.model.ChatRequest;
import com.intellibot.model.ChatResponse;
import com.intellibot.model.FAQ;
import com.intellibot.repository.FAQRepository;
import com.intellibot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller exposing chat, history, and administration endpoints.
 */
@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*") // Allows cross-origin requests for testing and frontend integration
public class ChatController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private FAQRepository faqRepository;

    /**
     * Main chat endpoint: processes message with NLP & TF-IDF similarity.
     */
    @PostMapping("/message")
    public ResponseEntity<ChatResponse> sendMessage(@RequestBody ChatRequest request) {
        ChatResponse response = chatService.processUserMessage(request);
        return ResponseEntity.ok(response);
    }

    /**
     * Retrieve chat history for the current session, optionally filtered by category.
     */
    @GetMapping("/history/{sessionId}")
    public ResponseEntity<List<ChatMessage>> getHistory(
            @PathVariable String sessionId,
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(chatService.getSessionHistory(sessionId, category));
    }

    /**
     * Clear chat history for the current session and category.
     */
    @DeleteMapping("/history/{sessionId}")
    public ResponseEntity<Map<String, String>> clearHistory(
            @PathVariable String sessionId,
            @RequestParam(required = false) String category) {
        chatService.clearHistory(sessionId, category);
        return ResponseEntity.ok(Map.of("status", "success", "message", "Conversation history cleared."));
    }

    /**
     * Admin / Analytics summary endpoint.
     */
    @GetMapping("/analytics")
    public ResponseEntity<Map<String, Object>> getAnalytics() {
        return ResponseEntity.ok(chatService.getAnalytics());
    }

    /**
     * Get all FAQs (Admin view or knowledge explorer).
     */
    @GetMapping("/faqs")
    public ResponseEntity<List<FAQ>> getAllFaqs() {
        return ResponseEntity.ok(faqRepository.findAll());
    }

    /**
     * Add a new FAQ entry dynamically.
     */
    @PostMapping("/faqs")
    public ResponseEntity<FAQ> addFaq(@RequestBody FAQ faq) {
        FAQ saved = faqRepository.save(faq);
        return ResponseEntity.ok(saved);
    }
}
