package com.spring.ai.first.first_project.controller;

import com.spring.ai.first.first_project.service.ChatSetvice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping
public class ChatController {

    private ChatSetvice chatSetvice;

    public ChatController(ChatSetvice chatSetvice) {
        this.chatSetvice = chatSetvice;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q) {
        return ResponseEntity.ok(chatSetvice.chatTemplate(q));
    }

    @GetMapping("/stream-chat")
    public ResponseEntity<Flux<String>> chat_stream( @RequestParam("q") String query){
        return ResponseEntity.ok(this.chatSetvice.streamChat(query));
    }
}
