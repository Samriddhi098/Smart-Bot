package com.example.bot.controller;

import com.example.bot.dto.ChatRequest;
import com.example.bot.dto.ChatResponse;
import com.example.bot.service.GeminiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ChatController {

    private final GeminiService geminiService;

    public ChatController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String reply = geminiService.generateReply(request.getMessage());
        return new ChatResponse(reply);
    }
}
