package com.intellibot.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * FAQ Entity representing a knowledge base entry.
 * Stores question variations, category/intent, and the corresponding answer.
 */
@Entity
@Table(name = "faqs")
public class FAQ {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(nullable = false, length = 500)
    private String question;

    @Column(columnDefinition = "TEXT")
    private String alternativeQuestions;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String answer;

    @Column(length = 500)
    private String keywords;

    public FAQ() {
    }

    public FAQ(String category, String question, String alternativeQuestions, String answer, String keywords) {
        this.category = category;
        this.question = question;
        this.alternativeQuestions = alternativeQuestions;
        this.answer = answer;
        this.keywords = keywords;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAlternativeQuestions() {
        return alternativeQuestions;
    }

    public void setAlternativeQuestions(String alternativeQuestions) {
        this.alternativeQuestions = alternativeQuestions;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    /**
     * Helper to retrieve all question variations (primary + alternatives)
     */
    public List<String> getAllQuestionVariations() {
        List<String> list = new ArrayList<>();
        if (question != null && !question.trim().isEmpty()) {
            list.add(question.trim());
        }
        if (alternativeQuestions != null && !alternativeQuestions.trim().isEmpty()) {
            String[] alts = alternativeQuestions.split(";");
            for (String alt : alts) {
                if (!alt.trim().isEmpty()) {
                    list.add(alt.trim());
                }
            }
        }
        return list;
    }
}
