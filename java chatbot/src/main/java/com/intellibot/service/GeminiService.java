package com.intellibot.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * GeminiService — Calls Google Gemini 1.5 Flash REST API for real-time AI answers.
 *
 * Used as a smart fallback inside ChatService when TF-IDF cosine similarity
 * does not find a confident match in the local FAQ knowledge base.
 *
 * The room category is injected as a system instruction so Gemini stays
 * strictly on-topic (e.g. only Java answers in the Java room).
 */
@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    @Value("${gemini.enabled:true}")
    private boolean geminiEnabled;

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public GeminiService(RestTemplateBuilder builder) {
        this.restTemplate = builder
                .setConnectTimeout(Duration.ofSeconds(10))
                .setReadTimeout(Duration.ofSeconds(30))
                .build();
    }

    /**
     * Asks Gemini a question, constrained to a specific subject domain.
     *
     * @param userQuestion  The user's question text
     * @param roomCategory  e.g. "Java Programming", "Python Programming", "ALL"
     * @return Gemini's answer string, or null if disabled / API call fails
     */
    public String askGemini(String userQuestion, String roomCategory) {
        if (!geminiEnabled) {
            return null;
        }

        if (apiKey == null || apiKey.isBlank() || apiKey.equals("YOUR_GEMINI_API_KEY_HERE")) {
            return null; // Key not configured — silently fall back to local FAQ
        }

        try {
            String systemPrompt = buildSystemPrompt(roomCategory);
            String fullPrompt = systemPrompt + "\n\nUser question: " + userQuestion;

            // Build the Gemini API request body
            Map<String, Object> requestBody = new HashMap<>();

            Map<String, Object> content = new HashMap<>();
            Map<String, Object> part = new HashMap<>();
            part.put("text", fullPrompt);
            content.put("parts", List.of(part));
            content.put("role", "user");
            requestBody.put("contents", List.of(content));

            // Generation config — keep answers concise and educational
            Map<String, Object> generationConfig = new HashMap<>();
            generationConfig.put("temperature", 0.7);
            generationConfig.put("maxOutputTokens", 1024);
            generationConfig.put("topP", 0.9);
            requestBody.put("generationConfig", generationConfig);

            // Safety settings — allow educational tech content
            requestBody.put("safetySettings", List.of(
                Map.of("category", "HARM_CATEGORY_HARASSMENT", "threshold", "BLOCK_NONE"),
                Map.of("category", "HARM_CATEGORY_HATE_SPEECH", "threshold", "BLOCK_NONE"),
                Map.of("category", "HARM_CATEGORY_DANGEROUS_CONTENT", "threshold", "BLOCK_MEDIUM_AND_ABOVE")
            ));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String urlWithKey = apiUrl + "?key=" + apiKey;
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(urlWithKey, entity, String.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return extractTextFromResponse(response.getBody());
            }

        } catch (Exception e) {
            System.err.println("[GeminiService] API call failed: " + e.getMessage());
        }

        return null;
    }

    /**
     * Builds a strict domain-specific system prompt for the current room.
     */
    private String buildSystemPrompt(String roomCategory) {
        String domain = (roomCategory != null && !roomCategory.equalsIgnoreCase("ALL"))
                ? roomCategory.replace(" Programming", "")
                : "Computer Science";

        String baseInstruction;
        if ("ALL".equalsIgnoreCase(roomCategory) || roomCategory == null) {
            baseInstruction = "You are IntelliBot, an expert AI tutor for Computer Science topics including " +
                    "Java, Python, JavaScript, AI, Machine Learning, DBMS, HTML/CSS, and Computer Networks.";
        } else {
            baseInstruction = "You are IntelliBot, an expert AI tutor specialized ONLY in " + domain + ". " +
                    "You MUST ONLY answer questions about " + domain + ". " +
                    "If the user asks about any other topic, politely refuse and say: " +
                    "'This question is outside the " + domain + " room. Please switch to the correct room in the sidebar.'";
        }

        return baseInstruction + "\n\n" +
                "FORMATTING RULES (follow exactly):\n" +
                "- Use **bold** for key terms\n" +
                "- Use numbered lists for steps\n" +
                "- Use bullet points for features/properties\n" +
                "- Wrap ALL code examples in triple backtick code blocks with the language tag: ```java, ```python, ```javascript, etc.\n" +
                "- Do NOT use # or ## heading symbols — use **bold** headings instead\n" +
                "- Keep the answer comprehensive, educational, and suitable for a final-year BCA student\n" +
                "- Always include at least one working code example when explaining a programming concept";
    }

    /**
     * Parses the Gemini REST API JSON response and extracts the generated text.
     */
    private String extractTextFromResponse(String responseBody) {
        try {
            JsonNode root = objectMapper.readTree(responseBody);
            JsonNode candidates = root.path("candidates");
            if (candidates.isArray() && candidates.size() > 0) {
                JsonNode firstCandidate = candidates.get(0);
                JsonNode content = firstCandidate.path("content");
                JsonNode parts = content.path("parts");
                if (parts.isArray() && parts.size() > 0) {
                    String text = parts.get(0).path("text").asText();
                    if (text != null && !text.isBlank()) {
                        return text.trim();
                    }
                }
            }
            // Check for error message in response
            JsonNode error = root.path("error");
            if (!error.isMissingNode()) {
                System.err.println("[GeminiService] API Error: " + error.path("message").asText());
            }
        } catch (Exception e) {
            System.err.println("[GeminiService] Failed to parse response: " + e.getMessage());
        }
        return null;
    }

    public boolean isEnabled() {
        return geminiEnabled && apiKey != null && !apiKey.isBlank() && !apiKey.equals("YOUR_GEMINI_API_KEY_HERE");
    }
}
