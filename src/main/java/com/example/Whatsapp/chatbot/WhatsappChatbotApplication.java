package com.example.Whatsapp.chatbot;

import com.example.Whatsapp.chatbot.model.MessageRequest;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WhatsappChatbotApplication {
	public static MessageRequest x = new MessageRequest();
	public static void main(String[] args) {
		SpringApplication.run(WhatsappChatbotApplication.class, args);
	}

}
