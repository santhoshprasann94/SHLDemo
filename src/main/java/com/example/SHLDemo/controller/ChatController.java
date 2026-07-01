package com.example.SHLDemo.controller;


import com.example.SHLDemo.model.ChatRequest;
import com.example.SHLDemo.model.ChatResponse;
import com.example.SHLDemo.shlService.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/health")
    public String healthCheck() {
        return "{\"status\": \"ok\"}";
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        return chatService.handleChat(request);
    }
}
