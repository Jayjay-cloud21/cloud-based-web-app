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

    public List<Map<String, Object>> querySongs(String title, String artist, String album, Integer year)
    {
        List<ScanFilter> filters = new ArrayList<>();

        if(title != null && !title.isEmpty())
        {
            filters.add(new ScanFilter("title").contains(title));
        }

        if(artist != null && !artist.isEmpty())
        {
            filters.add(new ScanFilter("artist").contains(artist));
        }

        if(album != null && !album.isEmpty())
        {
            filters.add(new ScanFilter("album").contains(album));
        }

        if(year != null )
        {
            filters.add(new ScanFilter("year").eq(year));
        }

        ItemCollection<ScanOutcome> items;

        if(filters.isEmpty())
        {
            items = table.scan();
        }
        else {
            items = table.scan(filters.toArray(new ScanFilter[0]));
        }

        List <Map<String,Object>> results = new ArrayList<>();

        for(Item item : items)
        {
            results.add(item.asMap());
        }

        return results;
    }

}
