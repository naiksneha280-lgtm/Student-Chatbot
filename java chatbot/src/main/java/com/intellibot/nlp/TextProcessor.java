package com.intellibot.nlp;

import edu.stanford.nlp.ling.CoreAnnotations;
import edu.stanford.nlp.ling.CoreLabel;
import edu.stanford.nlp.pipeline.Annotation;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;
import edu.stanford.nlp.util.CoreMap;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.regex.Pattern;

/**
 * TextProcessor handles Natural Language Processing using Stanford CoreNLP.
 * Includes tokenization, sentence splitting, normalization, stop-word removal,
 * and lemmatization.
 */
@Component
public class TextProcessor {

    private StanfordCoreNLP pipeline;
    private final Set<String> stopWords;
    private boolean coreNlpInitialized = false;

    // Comprehensive list of English stop words
    private static final String[] DEFAULT_STOP_WORDS = {
            "a", "about", "above", "after", "again", "against", "all", "am", "an", "and", "any", "are",
            "as", "at", "be", "because", "been", "before", "being", "below", "between", "both", "but",
            "by", "could", "did", "do", "does", "doing", "down", "during", "each", "few", "for",
            "from", "further", "had", "has", "have", "having", "he", "her", "here", "hers", "herself",
            "him", "himself", "his", "how", "i", "if", "in", "into", "is", "it", "its", "itself",
            "just", "me", "more", "most", "my", "myself", "no", "nor", "not", "of", "off", "on",
            "once", "only", "or", "other", "ought", "our", "ours", "ourselves", "out", "over", "own",
            "same", "she", "should", "so", "some", "such", "than", "that", "the", "their", "theirs",
            "them", "themselves", "then", "there", "these", "they", "this", "those", "through", "to",
            "too", "under", "until", "up", "very", "was", "we", "were", "what", "when", "where",
            "which", "while", "who", "whom", "why", "with", "would", "you", "your", "yours", "yourself",
            "yourselves", "tell", "explain", "give", "please", "know"
    };

    public TextProcessor() {
        this.stopWords = new HashSet<>(Arrays.asList(DEFAULT_STOP_WORDS));
        initializeCoreNLP();
    }

    /**
     * Initializes Stanford CoreNLP pipeline.
     */
    private void initializeCoreNLP() {
        try {
            Properties props = new Properties();
            // Lightweight tokenizer and sentence splitter that run without requiring huge external model files
            props.setProperty("annotators", "tokenize, ssplit");
            this.pipeline = new StanfordCoreNLP(props);
            this.coreNlpInitialized = true;
        } catch (Exception e) {
            System.err.println("Warning: Stanford CoreNLP initialized with fallback tokenizer: " + e.getMessage());
            this.coreNlpInitialized = false;
        }
    }

    /**
     * Preprocesses raw user text:
     * 1. Normalization (lowercase, strip special chars)
     * 2. Tokenization (Stanford CoreNLP)
     * 3. Stop-word removal
     * 4. Lemmatization / Stemming
     *
     * @param text Raw input string
     * @return List of clean, normalized tokens
     */
    public List<String> processText(String text) {
        if (text == null || text.trim().isEmpty()) {
            return Collections.emptyList();
        }

        // 1. Basic normalization
        String cleaned = text.toLowerCase().replaceAll("[^a-zA-Z0-9\\s+#]", " ");

        List<String> tokens = new ArrayList<>();

        if (coreNlpInitialized && pipeline != null) {
            try {
                Annotation document = new Annotation(cleaned);
                pipeline.annotate(document);

                List<CoreMap> sentences = document.get(CoreAnnotations.SentencesAnnotation.class);
                if (sentences != null) {
                    for (CoreMap sentence : sentences) {
                        for (CoreLabel token : sentence.get(CoreAnnotations.TokensAnnotation.class)) {
                            String word = token.word().toLowerCase().trim();
                            if (isValidToken(word)) {
                                tokens.add(lemmatize(word));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                tokens = fallbackTokenize(cleaned);
            }
        } else {
            tokens = fallbackTokenize(cleaned);
        }

        return tokens;
    }

    /**
     * Simple Porter-like rule lemmatizer for programming & FAQ vocabulary
     */
    public String lemmatize(String word) {
        if (word == null || word.length() <= 3) {
            return word;
        }
        if (word.endsWith("ing") && word.length() > 5) {
            return word.substring(0, word.length() - 3);
        }
        if (word.endsWith("ies") && word.length() > 4) {
            return word.substring(0, word.length() - 3) + "y";
        }
        if (word.endsWith("es") && word.length() > 4) {
            return word.substring(0, word.length() - 2);
        }
        if (word.endsWith("s") && !word.endsWith("ss") && word.length() > 3) {
            return word.substring(0, word.length() - 1);
        }
        if (word.endsWith("ed") && word.length() > 4) {
            return word.substring(0, word.length() - 2);
        }
        return word;
    }

    private boolean isValidToken(String token) {
        return token != null && token.length() > 1 && !stopWords.contains(token) && !token.matches("\\d+");
    }

    private List<String> fallbackTokenize(String text) {
        List<String> list = new ArrayList<>();
        String[] parts = text.split("\\s+");
        for (String p : parts) {
            String word = p.trim();
            if (isValidToken(word)) {
                list.add(lemmatize(word));
            }
        }
        return list;
    }

    public Set<String> getStopWords() {
        return stopWords;
    }
}
