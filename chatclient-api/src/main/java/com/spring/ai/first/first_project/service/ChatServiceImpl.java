package com.spring.ai.first.first_project.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatSetvice {

    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @Override
    public String chat(String query) {
        String prompt = "tell me about MS Dhoni";

        // call the llm for respose
        String content = chatClient.prompt()
                .user(prompt)
                .system("You are a cricket coach")
                .call()
                .content();

        return content;
    }
}
