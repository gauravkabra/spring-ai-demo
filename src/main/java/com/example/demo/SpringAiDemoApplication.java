package com.example.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAiDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiDemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner springAiDemo(ChatClient.Builder chatClientBuilder) {
		return args -> {
			System.out.println("=== Spring AI Demo Application ===");
			
			ChatClient chatClient = chatClientBuilder.build();
			
			// Basic chat example
			String response = chatClient.prompt()
				.user("Tell me a joke about programming")
				.call()
				.content();
			
			System.out.println("AI Response: " + response);
			
			// More advanced example with system prompt
			String advancedResponse = chatClient.prompt()
				.system("You are a helpful programming assistant. Provide clear, concise answers.")
				.user("Explain what Spring AI is in one sentence.")
				.call()
				.content();
			
			System.out.println("Advanced Response: " + advancedResponse);
		};
	}
}
