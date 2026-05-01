package com.cloudweb.loader;

import java.io.InputStream;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cloudweb.service.UserService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.annotation.Order;

@Configuration
public class LoginDataLoader {

    @Bean
    @Order(4)
    CommandLineRunner loadUsers(UserService userService) {
        return args -> {

            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream("static/premadeUsers.json");

            if (inputStream == null) {
                throw new RuntimeException("File not found");
            }

            JsonNode root = mapper.readTree(inputStream);

            JsonNode usersArray = root.get("users");

            if (usersArray == null || !usersArray.isArray()) {
                throw new RuntimeException("'users' array not found or invalid");
            }

            for (JsonNode node : usersArray) {

                String email = node.path("email").asText("");
                String user_name = node.path("user_name").asText("");
                String password = node.path("password").asText("");

                userService.createUser(email, user_name, password);
                System.out.println("User created: " + email + " - " + user_name);
            }
        };
    }
}
