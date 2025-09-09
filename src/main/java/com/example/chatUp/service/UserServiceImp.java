package com.example.chatUp.service;

import com.example.chatUp.data.User;
import com.example.chatUp.dto.request.CreateUserRequest;
import com.example.chatUp.dto.response.CreateUserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService{

//    @Autowired
//    private Pa

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {
        User createdUser = new User();
        return new CreateUserResponse();
    }
}
