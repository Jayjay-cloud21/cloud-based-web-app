package com.cloudweb.repository;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.document.spec.QuerySpec;
import com.amazonaws.services.dynamodbv2.document.utils.ValueMap;
import org.springframework.stereotype.Repository;

import com.amazonaws.services.dynamodbv2.document.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
public class SubscriptionRepository {
    private final Table table;

    public SubscriptionRepository(AmazonDynamoDB client)
    {
        DynamoDB dynamoDB = new DynamoDB(client);
        this.table = dynamoDB.getTable("subscription");
    }

    public List<Map<String, Object>> getUserSubscriptions(String email) {
        List<Map<String, Object>> results = new ArrayList<>();

        QuerySpec spec = new QuerySpec()
                .withKeyConditionExpression("email = :v_email")
                .withValueMap(new ValueMap()
                        .withString(":v_email", email));

        ItemCollection<QueryOutcome> items = table.query(spec);

        for (Item item : items) {
            results.add(item.asMap());
        }

        return results;
    }
}
