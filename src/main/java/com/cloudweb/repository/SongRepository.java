package com.cloudweb.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.document.*;

@Repository
public class SongRepository {

    private final Table table;

    public SongRepository(AmazonDynamoDB client) {
        DynamoDB dynamoDB = new DynamoDB(client);
        this.table = dynamoDB.getTable("music");
    }

    public List<Map<String, Object>> findAll() {
        List<Map<String, Object>> results = new ArrayList<>();

        ItemCollection<ScanOutcome> items = table.scan();

        for (Item item : items) {
            results.add(item.asMap());
        }

        return results;
    }

    public void save(String artist, String title, int year, String album, String imgUrl) {
        table.putItem(new Item()
                .withPrimaryKey("album", artist, "title", title)
                .withNumber("year", year)
                .withString("artist", album)
                .withString("img_url", imgUrl));
    }
}
