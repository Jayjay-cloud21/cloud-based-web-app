package com.cloudweb.loader;

import java.io.InputStream;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cloudweb.service.SongService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.annotation.Order;

@Configuration
public class SongDataLoader {

    @Bean
    @Order(2)
    CommandLineRunner loadSongs(SongService songService) {
        return args -> {

            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream("static/2026a2_songs.json");

            if (inputStream == null) {
                throw new RuntimeException("File not found");
            }

            JsonNode root = mapper.readTree(inputStream);

            JsonNode songsArray = root.get("songs");

            if (songsArray == null || !songsArray.isArray()) {
                throw new RuntimeException("'songs' array not found or invalid");
            }

            for (JsonNode node : songsArray) {

                String artist = node.path("artist").asText("");
                String title = node.path("title").asText("");

                int year = Integer.parseInt(node.path("year").asText("0"));

                String album = node.path("album").asText("");
                String imgUrl = node.path("img_url").asText("");

                songService.createSong(artist, title, year, album, imgUrl);
                System.out.println("Saved: " + artist + " - " + title);
            }
        };
    }
}
