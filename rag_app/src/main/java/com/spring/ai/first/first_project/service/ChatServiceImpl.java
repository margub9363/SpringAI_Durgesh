package com.spring.ai.first.first_project.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
@Slf4j
public class ChatServiceImpl implements ChatSetvice {

    private ChatClient chatClient;

    private VectorStore vectorStore;

    public ChatServiceImpl(ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

    @Value("classpath:/prompts/user-message.st")
    private Resource userMessage;

    @Value("classpath:/prompts/system-message.st")
    private Resource systemMessage;

    @Override
    public String chatTemplate(String query, String userId) {

        //load data form vector database
        SearchRequest searchRequest = SearchRequest.builder()
                .topK(5)
                .similarityThreshold(0.7)
                .query(query)
                .build();
        List<Document> documents = this.vectorStore.similaritySearch(searchRequest);
        List<String> documentList = documents.stream().map(Document::getText).toList();
        String contextData = String.join(", ", documentList);
        log.info("contextData=" + contextData);

        // similar result user query

        // pass in context


        return this.chatClient
                .prompt()
                .system(system-> system.text(this.systemMessage).param("documents", contextData))
                .user(user -> user.text(this.userMessage).param("query", query))
                .advisors(a -> a.param(
                        ChatMemory.CONVERSATION_ID, userId))
                .call()
                .content();
    }

    @Override
    public Flux<String> streamChat(String query) {
        return this.chatClient
                .prompt()
                .system(system -> system.text(this.systemMessage))
                .user(user-> user.text(this.userMessage).param("concept", query))
                .stream()
                .content();
    }

    @Override
    public void saveData(List<String> list) {
        System.out.println("Saving Data in DB");
        List<Document> documentList = list.stream().map(Document::new).toList();
        this.vectorStore.add(documentList);
        System.out.println("Saved Data in DB");
    }
}
