package com.example.SHLDemo.model;

import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ChatResponse {
    private String reply;
    private List<Recommendation> recommendations;
    private boolean endOfConversation;

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public List<Recommendation> getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(List<Recommendation> recommendations) {
        this.recommendations = recommendations;
    }

    public boolean isEndOfConversation() {
        return endOfConversation;
    }

    public void setEndOfConversation(boolean endOfConversation) {
        this.endOfConversation = endOfConversation;
    }
}
