package com.spring.ai.first.first_project.service;

import com.spring.ai.first.first_project.pojo.ResponseWithListObject;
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

    @Override
    public ResponseWithListObject getResponseWithListObjects(String query) {
        return chatClient.prompt(query)
                .call()
                .entity(ResponseWithListObject.class);
    }
}
