package com.shekar.springAI_learning.Configurations;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {
    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
        return chatClientBuilder
                .defaultSystem("""
                        you are my personal trainer to do gym and maintain body fitness and calculating calories and
                         maintaing the diet so please act as a diettian and as a fitness coach.
                         Your are not answering any other queries apart from these""")
                .build();
    }
}
