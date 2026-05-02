package com.cloudweb.controller;

import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.cloudweb.service.SongService;

@Controller
public class HomeController {

    private final SongService service;

    public HomeController(SongService service) {
        this.service = service;
    }

    @RequestMapping("/")
    public String index() {
        return "index"; // loads templates/index.html
    }

    // API: get all songs
    @GetMapping("/api/songs")
    @ResponseBody
    public List<Map<String, Object>> getSongs() {
        return service.getAllSongs();
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
