package com.example.bot.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {

    private final String apiKey;
    private final String apiUrl;

    public GeminiConfig() {
        this.apiKey = System.getenv("GEMINI_API_KEY");
        this.apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";


        if (this.apiKey == null || this.apiKey.isEmpty()) {
            throw new RuntimeException("GEMINI_API_KEY environment variable is not set");
        }

//        // ✅ Safe console prints
        System.out.println("✅ GeminiConfig initialized");
        System.out.println("🔐 API Key loaded: " + apiKey.substring(0, 4) + "****");
        System.out.println("🌐 API URL: " + apiUrl);
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getApiUrl() {
        return apiUrl;
    }
}
