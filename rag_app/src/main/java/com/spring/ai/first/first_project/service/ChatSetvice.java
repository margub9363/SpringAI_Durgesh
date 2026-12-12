package com.spring.ai.first.first_project.service;


import reactor.core.publisher.Flux;

import java.util.List;

public interface ChatSetvice {
    String chatTemplate(String q, String userId);

    Flux<String> streamChat(String query);

    void saveData(List<String> list);
}
