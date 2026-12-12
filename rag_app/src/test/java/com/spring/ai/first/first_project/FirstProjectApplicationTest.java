package com.spring.ai.first.first_project;


import com.spring.ai.first.first_project.helper.Helper;
import com.spring.ai.first.first_project.service.ChatServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class FirstProjectApplicationTest {

    @Autowired
    ChatServiceImpl chatService;

    @Test
    void saveDataToVectorDatabase() {
        System.out.print("Saving Data to Database");
        this.chatService.saveData(Helper.getData());
        System.out.print("Saved Data to Database");
    }

}