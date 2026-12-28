package com.spring.ai.chatbot.Serviceimpl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.spring.ai.chatbot.Entity.ResEntity;
import com.spring.ai.chatbot.Service.ChatBotService;

@Service
public class ChatBotServiceImpl implements ChatBotService {

	private ChatClient openAiClient;
	private ChatClient geminiAiClient;
	public ChatBotServiceImpl(
	        @Qualifier("openAiChatModel") ChatModel openAiChatModel,
	        @Qualifier("googleGenAiChatModel") ChatModel geminiChatModel) {
	    this.openAiClient = ChatClient.builder(openAiChatModel).build();
	    this.geminiAiClient = ChatClient.builder(geminiChatModel).build();
	}

//	public ChatClient chatclient;
//
//	public ChatBotServiceImpl(ChatClient.Builder builder) {
//		this.chatclient = builder.build();
//	}

	@Override
	public String chat(String q) {

		Prompt prompt = new Prompt(q);

		ChatResponse response = openAiClient.prompt(prompt).call().chatResponse();

		String content = response.getResult().getOutput().getText();

		ChatResponseMetadata metadata = response.getMetadata();
		System.out.println("Tokens used: " + metadata.getUsage().getTotalTokens());
		System.out.println(metadata + "metadata");

//	String content=chatclient.prompt()
//			.user(q)
//			//.system("Act As an Expert")
//			.call().content();
		// TODO Auto-generated method stub
		return content;
	}

	@Override
	public ResEntity entityRtnChat(String message) {
		ResEntity resEntity = new ResEntity();
		Prompt prompt = new Prompt(message);

		resEntity = openAiClient.prompt(prompt).call().entity(ResEntity.class);

		return resEntity;
	}
}
