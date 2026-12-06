package com.intellibot.nlp;

import com.intellibot.model.FAQ;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

/**
 * SimilarityMatcher computes question relevance using
 * Term Frequency - Inverse Document Frequency (TF-IDF)
 * and Cosine Similarity.
 */
@Component
public class SimilarityMatcher {

    @Autowired
    private TextProcessor textProcessor;

    public static class MatchResult {
        private final FAQ faq;
        private final double score;
        private final List<String> alternativeSuggestions;

        public MatchResult(FAQ faq, double score, List<String> alternativeSuggestions) {
            this.faq = faq;
            this.score = score;
            this.alternativeSuggestions = alternativeSuggestions;
        }

        public FAQ getFaq() {
            return faq;
        }

        public double getScore() {
            return score;
        }

        public List<String> getAlternativeSuggestions() {
            return alternativeSuggestions;
        }
    }

    /**
     * Finds the best matching FAQ for the user query from the corpus.
     */
    public MatchResult findBestMatch(String userQuery, List<FAQ> faqList, double threshold) {
        if (faqList == null || faqList.isEmpty() || userQuery == null || userQuery.trim().isEmpty()) {
            return new MatchResult(null, 0.0, Collections.emptyList());
        }

        List<String> queryTokens = textProcessor.processText(userQuery);
        if (queryTokens.isEmpty()) {
            return new MatchResult(null, 0.0, Collections.emptyList());
        }

        // Build document corpus from all FAQs (combining question + alternatives + keywords)
        List<List<String>> corpusTokens = new ArrayList<>();
        Map<Integer, FAQ> docToFaqMap = new HashMap<>();

        int docIndex = 0;
        for (FAQ faq : faqList) {
            for (String variation : faq.getAllQuestionVariations()) {
                String fullText = variation + " " + (faq.getKeywords() != null ? faq.getKeywords() : "");
                List<String> tokens = textProcessor.processText(fullText);
                corpusTokens.add(tokens);
                docToFaqMap.put(docIndex, faq);
                docIndex++;
            }
        }

        // Calculate Document Frequencies (DF)
        Map<String, Integer> dfMap = new HashMap<>();
        int totalDocuments = corpusTokens.size();

        for (List<String> doc : corpusTokens) {
            Set<String> uniqueTokens = new HashSet<>(doc);
            for (String token : uniqueTokens) {
                dfMap.put(token, dfMap.getOrDefault(token, 0) + 1);
            }
        }

        // Compute TF-IDF vector for User Query
        Map<String, Double> queryVector = computeTfIdfVector(queryTokens, dfMap, totalDocuments);

        // Compare with each document vector using Cosine Similarity
        FAQ bestFaq = null;
        double bestScore = 0.0;

        // Collect top scoring distinct FAQs for suggestions
        Map<FAQ, Double> scoredFaqs = new LinkedHashMap<>();

        for (int i = 0; i < corpusTokens.size(); i++) {
            List<String> docTokens = corpusTokens.get(i);
            Map<String, Double> docVector = computeTfIdfVector(docTokens, dfMap, totalDocuments);

            double similarity = computeCosineSimilarity(queryVector, docVector);
            FAQ candidateFaq = docToFaqMap.get(i);

            // Exact keyword containment boost
            if (candidateFaq.getKeywords() != null) {
                for (String qToken : queryTokens) {
                    if (candidateFaq.getKeywords().toLowerCase().contains(qToken)) {
                        similarity += 0.08;
                    }
                }
            }

            // Cap similarity at 1.0
            similarity = Math.min(1.0, similarity);

            if (similarity > bestScore) {
                bestScore = similarity;
                bestFaq = candidateFaq;
            }

            // Update top scores per FAQ (keep highest)
            Double currentMax = scoredFaqs.get(candidateFaq);
            if (currentMax == null || similarity > currentMax) {
                scoredFaqs.put(candidateFaq, similarity);
            }
        }

        // Sort scored FAQs by score descending (no lambda capturing non-final vars)
        List<Map.Entry<FAQ, Double>> sortedEntries = new ArrayList<>(scoredFaqs.entrySet());
        Collections.sort(sortedEntries, new Comparator<Map.Entry<FAQ, Double>>() {
            @Override
            public int compare(Map.Entry<FAQ, Double> a, Map.Entry<FAQ, Double> b) {
                return Double.compare(b.getValue(), a.getValue());
            }
        });

        // Generate suggested alternative questions
        List<String> suggestions = new ArrayList<>();
        final FAQ finalBestFaq = bestFaq;
        final double finalBestScore = bestScore;
        for (Map.Entry<FAQ, Double> entry : sortedEntries) {
            if (entry.getKey() != finalBestFaq || finalBestScore < threshold) {
                suggestions.add(entry.getKey().getQuestion());
                if (suggestions.size() >= 3) {
                    break;
                }
            }
        }

        return new MatchResult(bestFaq, Math.round(bestScore * 100.0) / 100.0, suggestions);
    }

    /**
     * Computes TF-IDF vector for a tokenized document.
     */
    private Map<String, Double> computeTfIdfVector(List<String> tokens, Map<String, Integer> dfMap, int totalDocs) {
        Map<String, Double> vector = new HashMap<>();
        if (tokens.isEmpty()) {
            return vector;
        }

        // Calculate Term Frequency (TF)
        Map<String, Integer> tfCount = new HashMap<>();
        for (String t : tokens) {
            tfCount.put(t, tfCount.getOrDefault(t, 0) + 1);
        }

        double docSize = tokens.size();
        for (Map.Entry<String, Integer> entry : tfCount.entrySet()) {
            String term = entry.getKey();
            double tf = entry.getValue() / docSize;
            int df = dfMap.getOrDefault(term, 1);
            // Smoothed Inverse Document Frequency (IDF)
            double idf = Math.log(1.0 + ((double) totalDocs + 1.0) / ((double) df + 1.0)) + 1.0;
            vector.put(term, tf * idf);
        }

        return vector;
    }

    /**
     * Calculates Cosine Similarity between two vectors:
     * cos(theta) = (A . B) / (||A|| * ||B||)
     */
    private double computeCosineSimilarity(Map<String, Double> v1, Map<String, Double> v2) {
        if (v1.isEmpty() || v2.isEmpty()) {
            return 0.0;
        }

        double dotProduct = 0.0;
        double normA = 0.0;
        double normB = 0.0;

        for (Map.Entry<String, Double> entry : v1.entrySet()) {
            String term = entry.getKey();
            double val1 = entry.getValue();
            normA += val1 * val1;
            if (v2.containsKey(term)) {
                dotProduct += val1 * v2.get(term);
            }
        }

        for (double val2 : v2.values()) {
            normB += val2 * val2;
        }

        if (normA == 0.0 || normB == 0.0) {
            return 0.0;
        }

        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }
}
