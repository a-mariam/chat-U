package com.example.chatUp.service;

import com.example.chatUp.dto.request.CreateUserRequest;
import com.example.chatUp.dto.response.CreateUserResponse;
import com.example.chatUp.exceptions.ChatUException;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    CreateUserResponse createUser(CreateUserRequest request) throws ChatUException;

}
