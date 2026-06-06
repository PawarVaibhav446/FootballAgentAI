package com.vaibhav.footballagentai.service;

import com.vaibhav.footballagentai.dto.ChatRequest;
import com.vaibhav.footballagentai.dto.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public ChatResponse ask(ChatRequest request) {

        return new ChatResponse(
                "Received: " + request.getQuestion()
        );
    }
}