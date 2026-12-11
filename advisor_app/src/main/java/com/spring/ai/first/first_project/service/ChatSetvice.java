package com.spring.ai.first.first_project.service;


import reactor.core.publisher.Flux;

public interface ChatSetvice {
    String chatTemplate(String q);

    Flux<String> streamChat(String query);
}
