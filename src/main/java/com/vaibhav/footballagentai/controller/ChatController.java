package com.vaibhav.footballagentai.controller;

import com.vaibhav.footballagentai.dto.ChatRequest;
import com.vaibhav.footballagentai.dto.ChatResponse;
import com.vaibhav.footballagentai.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ChatResponse ask(
            @RequestBody ChatRequest request) {

        return chatService.ask(request);
    }
}