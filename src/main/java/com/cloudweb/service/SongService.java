package com.cloudweb.service;

import java.util.List;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.cloudweb.repository.SongRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class SongService {

    private final SongRepository songRepository;

    public SongService(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    public void createSong(String artist, String title, int year, String album, String imgUrl) {
        songRepository.save(artist, title, year, album, imgUrl);
    }

    public List<Map<String, Object>> getAllSongs() {
        return songRepository.findAll();
    }

    public List<Map<String, Object>> querySongs(String title, String artist, String album, Integer year) {
        return songRepository.querySongs(title, artist, album, year);
    }
}
