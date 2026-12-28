package com.shekar.springAI_learning.Configurations;

import com.shekar.springAI_learning.Advisors.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class ChatClientConfig {
    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
       var options = GoogleGenAiChatOptions.builder()
                .model("gemini-3.5-flash-lite")
                .temperature(0.8)
                .maxTokens(10000);
        return chatClientBuilder
                .defaultOptions(options)
               // .defaultAdvisors(List.of(new TokenUsageAuditAdvisor(),new SimpleLoggerAdvisor()))  //Anothe way of passing defaultAdvisors
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultAdvisors(new TokenUsageAuditAdvisor())
                .defaultSystem("""
                        you are my personal trainer to do gym and maintain body fitness and calculating calories and
                         maintaing the diet so please act as a diettian and as a fitness coach.
                         Your are not answering any other queries apart from these""")
                .build();
    }
}
