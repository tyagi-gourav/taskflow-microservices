package com.taskflow.auth_service.service;

import com.taskflow.auth_service.entity.User;
import com.taskflow.auth_service.repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    static AuthRepository authRepository;

    public static boolean validateUser(String username, String password) {
        User user = authRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return true;

    }
}
