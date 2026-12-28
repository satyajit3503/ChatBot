package com.spring.ai.chatbot.Service;

import com.spring.ai.chatbot.Entity.ResEntity;

public interface ChatBotService {

	String chat(String q);

	ResEntity entityRtnChat(String message);
	
}
