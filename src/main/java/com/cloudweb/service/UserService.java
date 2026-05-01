package com.cloudweb.service;

import java.util.List;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.cloudweb.repository.UserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(String email, String user_name, String password) {
        userRepository.saveUser(email, user_name, password);
    }
    
}
