package com.cloudweb.controller;

import java.util.List;
import java.util.Map;

import com.cloudweb.service.SubscriptionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cloudweb.service.SongService;

@Controller
public class HomeController {

    private final SongService service;
    private final SubscriptionService subscriptionService;

    public HomeController(SongService service, SubscriptionService subscriptionService) {

        this.service = service;
        this.subscriptionService = subscriptionService;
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

    @GetMapping("/index")
    public String showMainPage(Model model, HttpSession session) {
        String email = (String) session.getAttribute("email");

        List<Map<String, Object>> subscriptions =
                subscriptionService.getUserSubscriptions(email);

        model.addAttribute("subscriptions", subscriptions);

        return "index";
    }

}
