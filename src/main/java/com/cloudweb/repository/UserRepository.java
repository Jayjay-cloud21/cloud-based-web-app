package com.cloudweb.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.document.*;

@Repository
public class UserRepository {

    private final Table table;

    public UserRepository(AmazonDynamoDB client) {
        DynamoDB dynamoDB = new DynamoDB(client);
        this.table = dynamoDB.getTable("login");
    }

    public void saveUser(String email, String user_name, String password) {
        table.putItem(new Item()
                .withPrimaryKey("email", email)
                .withString("user_name", user_name)
                .withString("password", password));
    }
}