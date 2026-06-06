package com.vaibhav.footballagentai.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final GeminiService geminiService;

    public String ask(String question) {

        return geminiService.askGemini(question);
    }
}