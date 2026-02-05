package com.example.bot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import com.example.bot.service.GeminiService;

import com.example.bot.dto.ChatRequest;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BotApplication {

	public static void main(String[] args) {
//		ChatRequest req = new ChatRequest();
//		req.setMessage("Hello Gemini");
//
//		System.out.println("DTO message = " + req.getMessage());
		SpringApplication.run(BotApplication.class, args);
//		System.out.print("Hello");
//		System.out.println("Hello");

	}

//	@Bean
//	CommandLineRunner testService(GeminiService geminiService) {
//		return args -> {
//			System.out.println("Calling Gemini service...");
//			String response = geminiService.generateReply("Say hello");
//			System.out.println("Gemini response:");
//			System.out.println(response);
//		};
//
//	}
}
