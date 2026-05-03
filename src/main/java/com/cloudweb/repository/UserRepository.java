package com.cloudweb.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.cloudweb.model.Song;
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

    public String getUsername(String email)
    {
        Item item = table.getItem("email", email);
        return item.getString("user_name");
    }

    public boolean validateLogin(String email, String password)
    {
        Item item = table.getItem("email", email);

        if (item == null) {
            return false;
        }

        String storedPassword = item.getString("password");
        return storedPassword.equals(password);
    }

    public boolean checkUserExists(String email)
    {
        Item item = table.getItem("email",email);

        return item != null;
    }

    public boolean registerUser(String email, String username, String password)
    {
        if(checkUserExists(email))
        {
            return false;
        }
        Item item = new Item()
                .withPrimaryKey("email", email)
                .withString("user_name",username)
                .withString("password", password);

            table.putItem(item);
        return true;
    }


}