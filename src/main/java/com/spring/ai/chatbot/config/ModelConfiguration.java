package com.spring.ai.chatbot.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.restclient.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelConfiguration {

	@Bean(name="openAiChatClient")
	public ChatClient openAiChatClient(OpenAiChatModel openAiChatModel) {
		return ChatClient.builder(openAiChatModel).build();
		
	}
	
	@Bean(name="geminiAiChatClient")
	public ChatClient gemniAiChatClient(GoogleGenAiChatModel geminiAiChatModel) {
		return ChatClient.builder(geminiAiChatModel).build();
	}

//	  @Bean
//	    public RestClientCustomizer ollamaAuthCustomizer(@Value("${ollama.api.key}") String apiKey) {
//	        return restClientBuilder -> restClientBuilder
//	                .defaultHeader("Authorization", "Bearer " + apiKey);
//	    }
//
//	    @Bean(name = "ollamaChatClient")
//	    public ChatClient ollamaChatClient(OllamaChatModel ollamaChatModel) {
//	        return ChatClient.builder(ollamaChatModel).build();
//	    }
	
}
