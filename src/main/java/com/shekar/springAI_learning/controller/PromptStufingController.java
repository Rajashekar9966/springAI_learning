package com.shekar.springAI_learning.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PromptStufingController {

    private final ChatClient chatClient;

    public PromptStufingController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Value("classpath:/promptTemplates/systemPromptTemp.ST")
    Resource systemPromptTemp;

    @GetMapping("/prompt-stuffing")
    public String promptStuffing(@RequestParam String message) {

        return chatClient
                .prompt()
                .system(systemPromptTemp)

                .user(message)
                .call()
                .content();

    }
}
