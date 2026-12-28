package com.shekar.springAI_learning.controller;

import com.shekar.springAI_learning.Advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {
   private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {

        return chatClient
                .prompt()
                //.advisors(new TokenUsageAuditAdvisor())  //adding advisors at request level
                //.system("act as a IT helpdesk team only") //adding System message at request level
                .user(message)
                .call()
                .content();

    }
}
