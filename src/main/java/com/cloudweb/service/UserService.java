package com.cloudweb.service;

import org.springframework.stereotype.Service;

import com.cloudweb.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(String email, String user_name, String password) {
        userRepository.saveUser(email, user_name, password);
    }

    public String getUsername(String email)
    {
        return userRepository.getUsername(email);
    }

    public boolean validateUser(String email, String password)
    {
        return userRepository.validateLogin(email,password);
    }

    public boolean registerUser(String email, String username, String password)
    {
        return userRepository.registerUser(email, username, password);
    }

}
