package com.spring.ai.first.first_project.service;

import com.spring.ai.first.first_project.pojo.ResponseWithListObject;

public interface ChatSetvice {

    String chat(String query);
    ResponseWithListObject getResponseWithListObjects(String query);
}
