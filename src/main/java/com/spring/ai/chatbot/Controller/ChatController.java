package com.spring.ai.chatbot.Controller;



import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.ai.chatbot.Entity.ResEntity;
import com.spring.ai.chatbot.Service.ChatBotService;

@RestController
public class ChatController {

private ChatBotService chatBotService;

//	ChatClient openAiChatClient;
//	ChatClient ollamaChatClient;
//	
//	ChatController(@Qualifier("openAiChatClient")  ChatClient openAiChatClient,@Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
//		this.openAiChatClient =openAiChatClient ;
//		this.ollamaChatClient=ollamaChatClient;
//	}
	

	public ChatController(ChatBotService chatBotService) {
		this.chatBotService=chatBotService;
}

	
	@GetMapping("/hello")
	public String hi() {
		return "jj";
	}
	

	@GetMapping("/chat")
	public String chat(@RequestParam(value = "q") String message) {
//		String response = ollamaChatClient.prompt(message).call().content();
		
		return chatBotService.chat(message);
		
	}
	
	@GetMapping("/v1/chat")
		public ResEntity entityRtnChat(@RequestParam(value = "q") String message) {

		return chatBotService.entityRtnChat(message);
		
	}
	
	
	
	
}
