package com.intellibot;

import com.intellibot.model.FAQ;
import com.intellibot.nlp.IntentRecognizer;
import com.intellibot.nlp.SimilarityMatcher;
import com.intellibot.nlp.TextProcessor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class IntelliBotApplicationTests {

    @Autowired
    private TextProcessor textProcessor;

    @Autowired
    private IntentRecognizer intentRecognizer;

    @Autowired
    private SimilarityMatcher similarityMatcher;

    @Test
    @DisplayName("Test 1: Context loads successfully")
    void contextLoads() {
        assertNotNull(textProcessor);
        assertNotNull(intentRecognizer);
        assertNotNull(similarityMatcher);
    }

    @Test
    @DisplayName("Test 2: Stanford NLP text processing and stop-word filtering")
    void testTextProcessor() {
        String input = "What are the four pillars of OOP in Java?";
        List<String> tokens = textProcessor.processText(input);

        // Verify stop-words 'what', 'are', 'the', 'of', 'in' are filtered
        assertFalse(tokens.contains("what"));
        assertFalse(tokens.contains("the"));
        assertTrue(tokens.contains("four"));
        assertTrue(tokens.contains("pillar")); // Lemmatized 'pillars' -> 'pillar'
    }

    @Test
    @DisplayName("Test 3: Intent Recognizer detects greetings and identities")
    void testIntentRecognizer() {
        assertEquals(IntentRecognizer.IntentType.GREETING, intentRecognizer.recognizeIntent("Hello IntelliBot"));
        assertEquals(IntentRecognizer.IntentType.FAREWELL, intentRecognizer.recognizeIntent("Goodbye see you later"));
        assertEquals(IntentRecognizer.IntentType.BOT_IDENTITY, intentRecognizer.recognizeIntent("Who are you?"));
        assertEquals(IntentRecognizer.IntentType.TECHNICAL_QUERY, intentRecognizer.recognizeIntent("Explain method overloading in Java"));
    }

    @Test
    @DisplayName("Test 4: TF-IDF and Cosine Similarity finds exact match")
    void testSimilarityMatcher() {
        List<FAQ> corpus = new ArrayList<>();
        corpus.add(new FAQ("Java", "What is Java?", "Define Java", "Java is a programming language.", "java,oop"));
        corpus.add(new FAQ("Python", "What is Python?", "Define Python", "Python is an interpreted language.", "python,scripting"));

        SimilarityMatcher.MatchResult match = similarityMatcher.findBestMatch("Tell me what is Java?", corpus, 0.2);

        assertNotNull(match.getFaq());
        assertEquals("What is Java?", match.getFaq().getQuestion());
        assertTrue(match.getScore() > 0.4, "Similarity score should be significant");
    }
}
