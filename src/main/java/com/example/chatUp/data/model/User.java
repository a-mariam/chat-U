package com.example.chatUp.data.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@ToString
@Table(name = "user")
public class User {

    private String userName;
    private String email;
    private String password;
    @Id
    private String id;
    private String profileImage;
}
