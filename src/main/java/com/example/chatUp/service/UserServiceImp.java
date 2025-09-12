package com.example.chatUp.service;

import com.example.chatUp.data.model.User;
import com.example.chatUp.dto.request.CreateUserRequest;
import com.example.chatUp.dto.response.CreateUserResponse;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService{

//    @Autowired
//    private Pa

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {
        User createdUser = new User();
        createdUser.setUserName(request.getUserName());
        createdUser.setEmail(request.getEmail());
        createdUser.setPassword(createdUser.getPassword());
        createdUser.setId("User1");
        return new CreateUserResponse("User1", "user created successfully", "euieuie");
    }
}
