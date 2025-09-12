package com.example.chatUp.service;

import com.example.chatUp.dto.request.CreateUserRequest;
import com.example.chatUp.dto.response.CreateUserResponse;
import com.example.chatUp.exceptions.ChatUException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class UserServiceTest {


    @Autowired
    private UserService userService;

    @Test
    void registerUserWithNullCredential(){
        CreateUserRequest createUserRequest = new CreateUserRequest();
        assertThrows(ChatUException.class, ()-> userService.createUser(createUserRequest));
    }

    @Test
    void userCanNotRegisterWithExistingEmail (){

    }


}
