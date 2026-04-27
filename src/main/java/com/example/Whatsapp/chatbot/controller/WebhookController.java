package com.example.Whatsapp.chatbot.controller;

import com.example.Whatsapp.chatbot.model.MessageRequest;
import com.example.Whatsapp.chatbot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
public class WebhookController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/webhook")
    public String receiveMessage(@RequestBody MessageRequest request) {
        return chatService.getReply(request);
    }

}