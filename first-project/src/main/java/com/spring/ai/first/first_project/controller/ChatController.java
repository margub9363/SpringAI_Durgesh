package com.spring.ai.first.first_project.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

    private final ChatClient openAiChatClient;

    private final ChatClient ollamaChatClient;

    public ChatController(ChatClient openAiChatClient, ChatClient ollamaChatClient) {
        this.openAiChatClient = openAiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q) {
//        String resultResponse = openAiChatClient.prompt(q).call().content();
        String resultResponse = ollamaChatClient.prompt(q).call().content();
        return ResponseEntity.ok(resultResponse);
    }
}
