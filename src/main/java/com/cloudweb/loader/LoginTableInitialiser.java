package com.cloudweb.loader;

import com.amazonaws.services.dynamodbv2.waiters.AmazonDynamoDBWaiters;
import com.amazonaws.waiters.WaiterParameters;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.model.*;
import org.springframework.core.annotation.Order;

@Configuration
public class LoginTableInitialiser {

    @Bean
    @Order(3)
    CommandLineRunner createUserTable(AmazonDynamoDB dynamoDB) {
        return args -> {

            String tableName = "login";

            try {
                CreateTableRequest request = new CreateTableRequest()
                        .withTableName(tableName)
                        .withKeySchema(
                                new KeySchemaElement("email", KeyType.HASH))
                        .withAttributeDefinitions(
                                new AttributeDefinition("email", ScalarAttributeType.S))
                        .withProvisionedThroughput(
                                new ProvisionedThroughput(10L, 10L));

                dynamoDB.createTable(request);

                System.out.println("Login table created");

            } catch (ResourceInUseException e) {
                System.out.println("Login table already exists");
            }

            AmazonDynamoDBWaiters waiters = dynamoDB.waiters();
            waiters.tableExists().run(new WaiterParameters<>(
                    new DescribeTableRequest().withTableName(tableName)));

            System.out.println("Login table is ACTIVE");
        };
    }
}

