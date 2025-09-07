package com.example.chatUp.service;

import com.example.chatUp.dto.request.CreateUserRequest;
import com.example.chatUp.dto.response.CreateUserResponse;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class UserServiceTest {


    @Autowired
    private UserService userService;

    @Test
    void registerUser(){
        CreateUserRequest createUserRequest = new CreateUserRequest();
        CreateUserResponse response = userService.createUser(createUserRequest);
        assertNotNull(response);
        assertNotNull(response.getId());
    }
}
