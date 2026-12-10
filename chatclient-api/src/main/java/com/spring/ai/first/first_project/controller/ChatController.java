package com.spring.ai.first.first_project.controller;

import com.spring.ai.first.first_project.pojo.ResponseWithListObject;
import com.spring.ai.first.first_project.service.ChatSetvice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

    private ChatSetvice chatSetvice;

    public ChatController(ChatSetvice chatSetvice) {
        this.chatSetvice = chatSetvice;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q) {
        var resultResponse = chatSetvice.chat(q);
        return ResponseEntity.ok(resultResponse);
    }

    @GetMapping("/response-with-list-items")
    public ResponseEntity<ResponseWithListObject> responseWithListItems(@RequestParam(value = "q", required = true) String q) {
        var resultResponse = chatSetvice
                .getResponseWithListObjects(q);
        return ResponseEntity.ok(resultResponse);
    }
}
