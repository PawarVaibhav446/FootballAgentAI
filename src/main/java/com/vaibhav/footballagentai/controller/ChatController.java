package com.vaibhav.footballagentai.controller;

import com.vaibhav.footballagentai.dto.ChatRequest;
import com.vaibhav.footballagentai.dto.ChatResponse;
import com.vaibhav.footballagentai.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ChatResponse ask(
            @RequestBody ChatRequest request) {

        return new ChatResponse(
                chatService.ask(request.getQuestion())
        );
    }
}