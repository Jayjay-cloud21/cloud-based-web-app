package com.cloudweb.controller;

import com.cloudweb.repository.SongRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SongApiController {

    private final SongRepository songRepository;

    public SongApiController(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    @GetMapping("/query")
    public List<Map<String, Object>> querySongs(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String artist,
            @RequestParam(required = false) String album,
            @RequestParam(required = false) Integer year
    ) {
        return songRepository.querySongs(title, artist, album, year);
    }
}