package com.example.chatUp.data.model;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Setter
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private String userName;
    private String email;
    private String password;
    private String id;
    private String profileImage;
}
