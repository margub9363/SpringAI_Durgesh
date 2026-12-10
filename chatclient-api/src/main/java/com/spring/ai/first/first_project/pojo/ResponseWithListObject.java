package com.spring.ai.first.first_project.pojo;

import java.time.Instant;
import java.util.List;

public class ResponseWithListObject {
    private String title;
    private List<String > contents;
    Instant firstRecognizedAt;

    public ResponseWithListObject(String title, List<String> contents, Instant firstRecognizedAt) {
        this.title = title;
        this.contents = contents;
        this.firstRecognizedAt = firstRecognizedAt;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getContents() {
        return contents;
    }

    public void setContents(List<String> contents) {
        this.contents = contents;
    }

    public Instant getFirstRecognizedAt() {
        return firstRecognizedAt;
    }

    public void setFirstRecognizedAt(Instant firstRecognizedAt) {
        this.firstRecognizedAt = firstRecognizedAt;
    }
}
