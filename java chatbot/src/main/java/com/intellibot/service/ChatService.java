package com.intellibot.service;

import com.intellibot.model.ChatMessage;
import com.intellibot.model.ChatRequest;
import com.intellibot.model.ChatResponse;
import com.intellibot.model.FAQ;
import com.intellibot.nlp.IntentRecognizer;
import com.intellibot.nlp.SimilarityMatcher;
import com.intellibot.repository.ChatMessageRepository;
import com.intellibot.repository.FAQRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.logging.Logger;

@Service
public class ChatService {

    @Autowired
    private FAQRepository faqRepository;

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @Autowired
    private IntentRecognizer intentRecognizer;

    @Autowired
    private SimilarityMatcher similarityMatcher;

    @Autowired
    private GeminiService geminiService;

    // Minimum confidence threshold for TF-IDF / Cosine Similarity match
    private static final double SIMILARITY_THRESHOLD = 0.25;

    /**
     * Processes incoming user message with STRICT domain enforcement:
     * When user is in a specific room (e.g. Java), it answers STRICTLY about that domain.
     * All messages are permanently logged to the database by sessionId and category.
     */
    @Transactional
    public ChatResponse processUserMessage(ChatRequest request) {
        String userText = (request.getMessage() != null) ? request.getMessage().trim() : "";
        String sessionId = (request.getSessionId() != null && !request.getSessionId().trim().isEmpty())
                ? request.getSessionId() : UUID.randomUUID().toString();
        String selectedCategory = (request.getCategory() != null && !request.getCategory().trim().isEmpty())
                ? request.getCategory().trim() : "ALL";

        if (userText.isEmpty()) {
            return new ChatResponse("Please enter a valid message or question.", "EMPTY", selectedCategory, 1.0, Collections.emptyList(), sessionId);
        }

        // 1. Recognize high-level intent
        IntentRecognizer.IntentType intentType = intentRecognizer.recognizeIntent(userText);
        String detectedIntent = intentType.name();
        String botReply;
        double confidence = 0.95;
        List<String> suggestedQuestions = new ArrayList<>();
        String currentRoomName = selectedCategory.replace(" Programming", "");

        // 2. Conversational Intent Handling
        switch (intentType) {
            case GREETING:
                if (!"ALL".equalsIgnoreCase(selectedCategory)) {
                    botReply = "Hello! Welcome to the dedicated **" + currentRoomName + "** Specialization Room. I am trained to answer questions strictly about " + currentRoomName + ".";
                    suggestedQuestions = getFallbackSuggestions(selectedCategory);
                } else {
                    botReply = "Hello! I am IntelliBot, your AI technical mentor. You can ask me questions about Java, Python, Artificial Intelligence, Machine Learning, DBMS, Web Development, and Computer Networks.";
                    suggestedQuestions = Arrays.asList("What is Java?", "What are the four pillars of OOP?", "Explain TF-IDF and Cosine Similarity");
                }
                break;

            case FAREWELL:
                botReply = "Goodbye! Thank you for using IntelliBot. Best of luck with your studies and coding journey!";
                suggestedQuestions = Arrays.asList("Hello", "Who are you?", "What can you do?");
                break;

            case GRATITUDE:
                botReply = "You're very welcome! I'm glad I could help. Let me know if you need any other " + currentRoomName + " clarification.";
                suggestedQuestions = getFallbackSuggestions(selectedCategory);
                break;

            case BOT_IDENTITY:
                botReply = "I am IntelliBot – an AI-powered chatbot created as a final-year BCA internship project. Currently active in the dedicated **" + currentRoomName + "** room.";
                suggestedQuestions = getFallbackSuggestions(selectedCategory);
                break;

            case HELP:
                botReply = "Here is what I can do in the **" + currentRoomName + "** room:\n" +
                           "• Answer technical questions strictly related to " + currentRoomName + "\n" +
                           "• Keep your entire " + currentRoomName + " conversation history saved in the database\n" +
                           "• To ask about other languages, simply switch to their room in the left sidebar!";
                suggestedQuestions = getFallbackSuggestions(selectedCategory);
                break;

            case TECHNICAL_QUERY:
            default:
                SimilarityMatcher.MatchResult matchResult;

                // =========================================================================
                // STRICT DOMAIN ISOLATION LOGIC
                // =========================================================================
                if (!"ALL".equalsIgnoreCase(selectedCategory)) {
                    // Search strictly within the current category FAQs
                    List<FAQ> categoryFaqs = faqRepository.findByCategoryIgnoreCase(selectedCategory);
                    matchResult = similarityMatcher.findBestMatch(userText, categoryFaqs, SIMILARITY_THRESHOLD);

                    if (matchResult.getFaq() != null && matchResult.getScore() >= SIMILARITY_THRESHOLD) {
                        // Match found inside the current room!
                        FAQ matchedFaq = matchResult.getFaq();
                        botReply = matchedFaq.getAnswer();
                        detectedIntent = matchedFaq.getCategory();
                        confidence = matchResult.getScore();
                        suggestedQuestions = matchResult.getAlternativeSuggestions();
                    } else {
                        // No good in-room FAQ match.
                        // STEP 1: Try Gemini AI FIRST for a real-time answer
                        String geminiAnswer = geminiService.askGemini(userText, selectedCategory);
                        if (geminiAnswer != null && !geminiAnswer.isBlank()) {
                            botReply = geminiAnswer;
                            detectedIntent = "AI_GENERATED";
                            confidence = 0.95;
                            suggestedQuestions = getFallbackSuggestions(selectedCategory);
                        } else {
                            // STEP 2: Gemini unavailable — fall back to cross-domain check
                            List<FAQ> allFaqs = faqRepository.findAll();
                            SimilarityMatcher.MatchResult crossMatch = similarityMatcher.findBestMatch(userText, allFaqs, SIMILARITY_THRESHOLD);

                            if (crossMatch.getFaq() != null && crossMatch.getScore() >= SIMILARITY_THRESHOLD) {
                                String otherCategory = crossMatch.getFaq().getCategory();

                                if (otherCategory.equalsIgnoreCase(selectedCategory)) {
                                    // Same room — use this FAQ
                                    botReply = crossMatch.getFaq().getAnswer();
                                    detectedIntent = otherCategory;
                                    confidence = crossMatch.getScore();
                                    suggestedQuestions = crossMatch.getAlternativeSuggestions();
                                } else {
                                    // Different room — RESTRICT
                                    String otherRoomName = otherCategory.replace(" Programming", "");
                                    botReply = "⚠️ **Strict Domain Restriction:** You are currently in the **" + currentRoomName + "** room.\n\n" +
                                               "I am configured to answer strictly questions about **" + currentRoomName + "** here. " +
                                               "I cannot answer questions about **" + otherRoomName + "** in this room.\n\n" +
                                               "👉 **To ask about " + otherRoomName + ":** Please click on the **" + otherRoomName + "** room in the left sidebar.\n\n" +
                                               "Here are some " + currentRoomName + " topics you can explore:";
                                    detectedIntent = "RESTRICTED_" + otherCategory;
                                    confidence = crossMatch.getScore();
                                    suggestedQuestions = getFallbackSuggestions(selectedCategory);
                                }
                            } else {
                                // No match anywhere — static fallback
                                confidence = matchResult.getScore();
                                detectedIntent = "UNKNOWN";
                                botReply = "I am trained to answer strictly questions about **" + currentRoomName + "** in this room.\n\n" +
                                           "Please ask a question related to " + currentRoomName + ", or select one of the suggested topics below:";
                                suggestedQuestions = getFallbackSuggestions(selectedCategory);
                            }
                        }
                    }
                } else {
                    // Global Mode ("ALL" Room)
                    List<FAQ> allFaqs = faqRepository.findAll();
                    matchResult = similarityMatcher.findBestMatch(userText, allFaqs, SIMILARITY_THRESHOLD);

                    if (matchResult.getFaq() != null && matchResult.getScore() >= SIMILARITY_THRESHOLD) {
                        FAQ matchedFaq = matchResult.getFaq();
                        botReply = matchedFaq.getAnswer();
                        detectedIntent = matchedFaq.getCategory();
                        confidence = matchResult.getScore();
                        suggestedQuestions = matchResult.getAlternativeSuggestions();
                    } else {
                        // No local FAQ match in ALL room — try Gemini AI
                        String geminiAnswer = geminiService.askGemini(userText, "ALL");
                        if (geminiAnswer != null && !geminiAnswer.isBlank()) {
                            botReply = geminiAnswer;
                            detectedIntent = "AI_GENERATED";
                            confidence = 0.95;
                            suggestedQuestions = Arrays.asList("What is Java?", "What are the four pillars of OOP?", "What are ACID properties in DBMS?");
                        } else {
                            confidence = matchResult.getScore();
                            detectedIntent = "UNKNOWN";
                            botReply = "I am not completely certain about that specific question. Here are some topics you can explore:";
                            suggestedQuestions = Arrays.asList("What is Java?", "What are the four pillars of OOP?", "What are ACID properties in DBMS?");
                        }
                    }
                }

                if (suggestedQuestions.isEmpty()) {
                    suggestedQuestions = getFallbackSuggestions(selectedCategory);
                }
                break;
        }

        // 3. Persist messages to Database mapped to sessionId AND category!
        try {
            ChatMessage userMsg = new ChatMessage(sessionId, selectedCategory, "USER", userText, detectedIntent, 1.0);
            ChatMessage botMsg = new ChatMessage(sessionId, selectedCategory, "BOT", botReply, detectedIntent, confidence);
            chatMessageRepository.save(userMsg);
            chatMessageRepository.save(botMsg);
        } catch (Exception e) {
            System.err.println("Database logging warning: " + e.getMessage());
        }

        return new ChatResponse(botReply, detectedIntent, selectedCategory, confidence, suggestedQuestions, sessionId);
    }

    /**
     * Retrieves chat history filtered by session and specific category.
     */
    public List<ChatMessage> getSessionHistory(String sessionId, String category) {
        if (category != null && !category.trim().isEmpty() && !"ALL".equalsIgnoreCase(category)) {
            return chatMessageRepository.findBySessionIdAndCategoryOrderByTimestampAsc(sessionId, category.trim());
        }
        return chatMessageRepository.findBySessionIdOrderByTimestampAsc(sessionId);
    }

    /**
     * Clears chat history for a session and category.
     */
    @Transactional
    public void clearHistory(String sessionId, String category) {
        if (category != null && !category.trim().isEmpty() && !"ALL".equalsIgnoreCase(category)) {
            chatMessageRepository.deleteBySessionIdAndCategory(sessionId, category.trim());
        } else {
            chatMessageRepository.deleteBySessionId(sessionId);
        }
    }

    /**
     * Provides category-specific fallback suggestions.
     */
    public List<String> getFallbackSuggestions(String category) {
        if ("ALL".equalsIgnoreCase(category) || category == null) {
            return Arrays.asList("What is Java?", "What is Python?", "What are ACID properties in DBMS?");
        }
        List<FAQ> categoryFaqs = faqRepository.findByCategoryIgnoreCase(category);
        List<String> list = new ArrayList<>();
        for (int i = 0; i < Math.min(3, categoryFaqs.size()); i++) {
            list.add(categoryFaqs.get(i).getQuestion());
        }
        if (list.isEmpty()) {
            list = Arrays.asList("Explain OOP concepts", "What are ACID properties?", "What is TF-IDF?");
        }
        return list;
    }

    /**
     * Returns stats for admin dashboard and viva presentation.
     */
    public Map<String, Object> getAnalytics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalFaqs", faqRepository.count());
        stats.put("totalMessages", chatMessageRepository.count());
        return stats;
    }
}
