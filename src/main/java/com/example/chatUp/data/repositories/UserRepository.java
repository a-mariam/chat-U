package com.example.chatUp.data.repositories;
import com.example.chatUp.data.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String>{
}
