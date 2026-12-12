package com.spring.ai.first.first_project.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AiConfig {

    private Logger logger = LoggerFactory.getLogger(AiConfig.class);

//    @Bean
//    public ChatMemory chatMemory(JdbcChatMemoryRepository repository) {
//
//        return MessageWindowChatMemory.builder()
//                .chatMemoryRepository(repository)
//                .maxMessages(20)
//                .build();
//    }

//    @Bean
//    public ChatMemory chatMemory(InMemoryChatMemoryRepository inMemoryChatMemoryRepository) {
//
//        return MessageWindowChatMemory.builder()
//                .maxMessages(10)
//                .chatMemoryRepository(inMemoryChatMemoryRepository)
//                .build();
//    }
    @Bean
    public ChatMemory chatMemory(ChatMemoryRepository inMemoryChatMemoryRepository) {

        return MessageWindowChatMemory.builder()
                .maxMessages(10)
                .chatMemoryRepository(inMemoryChatMemoryRepository)
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, ChatMemory chatMemory) {

        this.logger.info("ChatMemoryImplementation class: " + chatMemory.getClass().getName());

        MessageChatMemoryAdvisor messageChatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();

        return builder
                .defaultAdvisors(messageChatMemoryAdvisor, new SimpleLoggerAdvisor())
//                .defaultSystem("You are a helpful coding assistant. You are an expert in coding.")
                .defaultOptions(OpenAiChatOptions.builder()
                        .model("gpt-4o-mini")
                        .temperature(0.3)
                        .maxTokens(200))
                .build();
    }
}
