package com.example.SHLDemo.shlService;

import com.example.SHLDemo.model.ChatRequest;
import com.example.SHLDemo.model.ChatResponse;
import com.example.SHLDemo.model.Recommendation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {

    @Autowired
    private CatalogService catalogService;

    public ChatResponse handleChat(ChatRequest request) {
        List<String> messages = request.getMessages();
        String userMessage = messages.get(messages.size() - 1).toLowerCase();

        ChatResponse response = new ChatResponse();

        if (userMessage.contains("java developer")) {
            response.setReply("Sure. What is the seniority level?");
            response.setEndOfConversation(false);
        } else if (userMessage.contains("mid-level")) {
            response.setReply("Got it. Here are 5 assessments that fit a mid-level Java dev with stakeholder needs.");

            // Fetch recommendations from the catalog
            List<Recommendation> recommendations = catalogService.fetchIndividualTestSolutions()
                    .stream()
                    .filter(item -> item.getName().toLowerCase().contains("java") || item.getTestType().equalsIgnoreCase("K"))
                    .limit(5)
                    .map(item -> new Recommendation(item.getName(), item.getUrl(), item.getTestType()))
                    .collect(Collectors.toList());

            response.setRecommendations(recommendations);
            response.setEndOfConversation(false);
        } else {
            response.setReply("Sorry, I need more details to recommend assessments.");
            response.setEndOfConversation(false);
        }

        return response;
    }
}
