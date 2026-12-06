package com.intellibot.nlp;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.regex.Pattern;

/**
 * IntentRecognizer determines the user's conversational intent
 * using pattern matching, NLP keywords, and domain classification.
 *
 * Key rule: if the message contains a greeting word BUT ALSO contains
 * technical content (question words, code keywords, topic words),
 * it is classified as TECHNICAL_QUERY — not GREETING.
 */
@Component
public class IntentRecognizer {

    public enum IntentType {
        GREETING,
        FAREWELL,
        GRATITUDE,
        HELP,
        BOT_IDENTITY,
        TECHNICAL_QUERY,
        UNKNOWN
    }

    // Pure greeting words (only relevant when message is JUST a greeting)
    private static final Pattern GREETING_PATTERN = Pattern.compile(
        "\\b(hi|hello|hey|greetings|good\\s+(morning|afternoon|evening)|hola|namaste)\\b",
        Pattern.CASE_INSENSITIVE
    );

    // Farewells
    private static final Pattern FAREWELL_PATTERN = Pattern.compile(
        "\\b(bye|goodbye|see\\s+you|cya|take\\s+care|farewell|quit|exit)\\b",
        Pattern.CASE_INSENSITIVE
    );

    // Gratitude
    private static final Pattern GRATITUDE_PATTERN = Pattern.compile(
        "\\b(thank\\s+you|thanks|thank\\s+u|thx|appreciate\\s+it|grateful)\\b",
        Pattern.CASE_INSENSITIVE
    );

    // Bot Identity
    private static final Pattern BOT_IDENTITY_PATTERN = Pattern.compile(
        "\\b(who\\s+are\\s+you|what\\s+is\\s+your\\s+name|who\\s+created\\s+you|who\\s+built\\s+you|tell\\s+me\\s+about\\s+yourself|what\\s+is\\s+intellibot)\\b",
        Pattern.CASE_INSENSITIVE
    );

    // Help menu
    private static final Pattern HELP_PATTERN = Pattern.compile(
        "\\b(help|guide\\s+me|how\\s+to\\s+use|what\\s+can\\s+you\\s+do|menu|topics|capabilities)\\b",
        Pattern.CASE_INSENSITIVE
    );

    /**
     * Technical signals — if any of these are present, the message is a TECHNICAL_QUERY
     * even if it also contains a greeting word like "hi" or "hello".
     */
    private static final Pattern TECHNICAL_SIGNAL_PATTERN = Pattern.compile(
        "\\b(what|how|why|when|where|which|explain|define|describe|difference|compare|" +
        "example|code|program|write|create|build|show|implement|function|method|class|" +
        "loop|array|list|object|variable|string|int|type|syntax|error|debug|fix|run|" +
        "java|python|javascript|js|html|css|sql|database|api|spring|django|flask|" +
        "algorithm|data\\s+structure|oop|recursion|sort|search|compile|execute|" +
        "simple|basic|advanced|project|help\\s+me\\s+(with|understand|learn)|" +
        "want|need|give\\s+me|tell\\s+me|can\\s+you|please|show\\s+me)\\b",
        Pattern.CASE_INSENSITIVE
    );

    /**
     * Recognizes intent from the raw message.
     * Priority: Farewell > Gratitude > BotIdentity > Technical check > Greeting > Help > Technical
     */
    public IntentType recognizeIntent(String rawText) {
        if (rawText == null || rawText.trim().isEmpty()) {
            return IntentType.UNKNOWN;
        }

        String trimmed = rawText.trim();

        // 1. Farewell — always farewell (bye, exit, etc.)
        if (FAREWELL_PATTERN.matcher(trimmed).find()) {
            return IntentType.FAREWELL;
        }

        // 2. Gratitude — always gratitude
        if (GRATITUDE_PATTERN.matcher(trimmed).find()) {
            return IntentType.GRATITUDE;
        }

        // 3. Bot Identity — always identity
        if (BOT_IDENTITY_PATTERN.matcher(trimmed).find()) {
            return IntentType.BOT_IDENTITY;
        }

        // 4. If message has a greeting word AND technical content → TECHNICAL_QUERY
        //    Example: "hi i want a simple code in python" → TECHNICAL_QUERY
        boolean hasGreeting = GREETING_PATTERN.matcher(trimmed).find();
        boolean hasTechnicalContent = TECHNICAL_SIGNAL_PATTERN.matcher(trimmed).find();

        if (hasGreeting && hasTechnicalContent) {
            return IntentType.TECHNICAL_QUERY;
        }

        // 5. Pure greeting (short message, no technical content)
        //    Example: "hi", "hello", "hey there" → GREETING
        if (hasGreeting && trimmed.split("\\s+").length <= 4) {
            return IntentType.GREETING;
        }

        // 6. Help request
        if (HELP_PATTERN.matcher(trimmed).find()) {
            return IntentType.HELP;
        }

        // 7. Default: treat as Technical Query → TF-IDF + Gemini will handle it
        return IntentType.TECHNICAL_QUERY;
    }

    /**
     * Detects specific domain category for conversational context.
     */
    public String detectCategory(String text) {
        String lower = text.toLowerCase();
        if (lower.contains("java") || lower.contains("jvm") || lower.contains("jdk") || lower.contains("oops") || lower.contains("garbage collector")) {
            return "Java Programming";
        }
        if (lower.contains("python") || lower.contains("django") || lower.contains("flask") || lower.contains("list comprehension") || lower.contains("pip")) {
            return "Python Programming";
        }
        if (lower.contains("artificial intelligence") || lower.contains(" ai ") || lower.contains("nlp") || lower.contains("neural")) {
            return "Artificial Intelligence";
        }
        if (lower.contains("machine learning") || lower.contains("deep learning") || lower.contains("supervised") || lower.contains("unsupervised")) {
            return "Machine Learning";
        }
        if (lower.contains("sql") || lower.contains("dbms") || lower.contains("database") || lower.contains("normalization") || lower.contains("acid")) {
            return "Database Management Systems";
        }
        if (lower.contains("html") || lower.contains("css") || lower.contains("flexbox") || lower.contains("responsive") || lower.contains("dom")) {
            return "HTML and CSS";
        }
        if (lower.contains("javascript") || lower.contains(" js ") || lower.contains("closure") || lower.contains("promise") || lower.contains("async")) {
            return "JavaScript";
        }
        if (lower.contains("network") || lower.contains("tcp") || lower.contains("udp") || lower.contains("osi") || lower.contains("ip address") || lower.contains("router")) {
            return "Computer Networks";
        }
        if (lower.contains("roadmap") || lower.contains("learn") || lower.contains("learning path") || lower.contains("study plan") || lower.contains("from scratch")) {
            return "Learning Roadmap";
        }
        return "General";
    }
}
