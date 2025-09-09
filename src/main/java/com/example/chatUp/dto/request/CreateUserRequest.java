package com.example.chatUp.dto.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateUserRequest {

    private String email;
    private String password;
    private String userName;

}
