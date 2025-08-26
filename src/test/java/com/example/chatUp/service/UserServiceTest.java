package com.example.chatUp.service;

import com.example.chatUp.dto.CreateUserRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTest {


    @Autowired
    private UserService userService;

    @Test
    void registerUser(){
        CreateUserRequest createUserRequest = new CreateUserRequest('jrf', 'usuifu', 'iufhu');
        userService
    }
}
