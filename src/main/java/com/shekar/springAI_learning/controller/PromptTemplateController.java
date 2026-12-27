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
public class PromptTemplateController {

    private final ChatClient chatClient;

    public PromptTemplateController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Value("classpath:/promptTemplates/userPromptTemp.ST")
    Resource userPromptTemplate;

    @GetMapping("/email")
    public String email(@RequestParam String customerName, @RequestParam String customerMessage) {

        return chatClient
                .prompt()
                .system("""
                        You are a professional customer service representative.
                        
                        Your responsibility is to respond to customer queries
                        through professional emails.
                        
                        Follow these instructions:
                        - Address the customer by name.
                        - Be polite, professional and empathetic.
                        - Acknowledge the customer's concern.
                        - Suggest an appropriate solution or next steps.
                        - Do not make false promises or invent information.
                        - Include a subject line and professional closing.
                        - Return only the email content.
                        """)

                .user(promptTtemplateSpec -> promptTtemplateSpec.text(userPromptTemplate)
                        .param("customerName",customerName)
                        .param("customerMessage",customerMessage))
                .call()
                .content();

    }
}
