package com.example.chatUp.service;

import com.example.chatUp.dto.request.CreateUserRequest;
import com.example.chatUp.dto.response.CreateUserResponse;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService{

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {

        return new CreateUserResponse();
    }
}
