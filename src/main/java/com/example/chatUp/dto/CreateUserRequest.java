package com.example.chatUp.dto;


public class CreateUserRequest {

    private String id;
    private String email;
    private String password;

    public CreateUserRequest(String id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }
}
