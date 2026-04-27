package com.example.Whatsapp.chatbot.model;


import lombok.Data;

@Data
public class MessageRequest {
    private String from;
    private String message;

    // getters and setters
}