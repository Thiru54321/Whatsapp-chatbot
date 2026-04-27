package com.example.Whatsapp.chatbot.service;

import com.example.Whatsapp.chatbot.model.MessageRequest;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String getReply(MessageRequest request) {

        String msg = request.getMessage().toLowerCase();

        // LOG (IMPORTANT)
        System.out.println("Incoming message from " + request.getFrom() + ": " + msg);

        if (msg.equals("hi")) {
            return "Hello";
        } else if (msg.equals("bye")) {
            return "Goodbye";
        } else {
            return "I don't understand";
        }
    }
}