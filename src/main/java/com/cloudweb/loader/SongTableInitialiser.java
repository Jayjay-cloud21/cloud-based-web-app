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
public class SongTableInitialiser {

    @Bean
    @Order(1)
    CommandLineRunner createTable(AmazonDynamoDB dynamoDB) {
        return args -> {

            String tableName = "music";

            try {
                CreateTableRequest request = new CreateTableRequest()
                        .withTableName(tableName)
                        .withKeySchema(
                                new KeySchemaElement("artist", KeyType.HASH),
                                new KeySchemaElement("title", KeyType.RANGE))
                        .withAttributeDefinitions(
                                new AttributeDefinition("artist", ScalarAttributeType.S),
                                new AttributeDefinition("title", ScalarAttributeType.S))
                        .withProvisionedThroughput(
                                new ProvisionedThroughput(10L, 10L));

                dynamoDB.createTable(request);

                System.out.println("Table created");

            } catch (ResourceInUseException e) {
                System.out.println("Table already exists");
            }

            AmazonDynamoDBWaiters waiters = dynamoDB.waiters();
            waiters.tableExists().run(new WaiterParameters<>(
                    new DescribeTableRequest().withTableName(tableName)));

            System.out.println("Table is ACTIVE");
        };
    }
}
