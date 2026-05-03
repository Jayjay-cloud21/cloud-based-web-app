package com.cloudweb.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.cloudweb.repository.SongRepository;
import com.cloudweb.service.SubscriptionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cloudweb.service.SongService;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    private final SongService service;
    private final SubscriptionService subscriptionService;
    private final SongRepository songRepository;

    public HomeController(SongService service, SubscriptionService subscriptionService, SongRepository songRepository) {

        this.service = service;
        this.subscriptionService = subscriptionService;
        this.songRepository = songRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/index";
    }

    @GetMapping("/index")
    public String index(Model model, HttpSession session,
                        @RequestParam(required = false) String title,
                        @RequestParam(required = false) String artist,
                        @RequestParam(required = false) String album,
                        @RequestParam(required = false) Integer year) {

        String email = (String) session.getAttribute("email");

        if (email == null) {
            return "redirect:/login";
        }

        //  load subscriptions
        List<Map<String, Object>> userSubscriptions = subscriptionService.getUserSubscriptions(email);

        model.addAttribute("subscriptions",
                userSubscriptions);

        // build a set of subscribed song for lookup
        Set<String> subscribedKeys = userSubscriptions.stream()
                .map(s -> s.get("album") + "#" + s.get("title"))
                .collect(java.util.stream.Collectors.toSet());
        model.addAttribute("subscribedKeys", subscribedKeys);

        List<Map<String, Object>> results = null;

        if (title != null || artist != null || album != null || year != null) {


            session.setAttribute("lastTitle", title);
            session.setAttribute("lastArtist", artist);
            session.setAttribute("lastAlbum", album);
            session.setAttribute("lastYear", year);

            results = songRepository.querySongs(title, artist, album, year);

            if (results.isEmpty()) {
                model.addAttribute("queryMessage",
                        "No result is retrieved. Please query again");
            }

        } else {
            // Restore previous query
            String lastTitle = (String) session.getAttribute("lastTitle");
            String lastArtist = (String) session.getAttribute("lastArtist");
            String lastAlbum = (String) session.getAttribute("lastAlbum");
            Integer lastYear = (Integer) session.getAttribute("lastYear");

            if (lastTitle != null || lastArtist != null || lastAlbum != null || lastYear != null) {
                results = songRepository.querySongs(lastTitle, lastArtist, lastAlbum, lastYear);
            }
        }

        model.addAttribute("results", results);

        return "index";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/query")
    public String queryRedirect(@RequestParam(required = false) String title,
                                @RequestParam(required = false) String artist,
                                @RequestParam(required = false) String album,
                                @RequestParam(required = false) Integer year,
                                RedirectAttributes redirectAttributes) {

        boolean allEmpty = (title == null || title.isBlank()) &&
                (artist == null || artist.isBlank()) &&
                (album == null || album.isBlank()) &&
                (year == null);

        if (allEmpty) {
            redirectAttributes.addFlashAttribute("queryMessage", "Please enter at least one search field.");
            return "redirect:/index";
        }

        redirectAttributes.addAttribute("title", title);
        redirectAttributes.addAttribute("artist", artist);
        redirectAttributes.addAttribute("album", album);
        redirectAttributes.addAttribute("year", year);

        return "redirect:/index";
    }

    @PostMapping("/subscribe")
    public String subscribe(@RequestParam String title,
                            @RequestParam String artist,
                            @RequestParam String album,
                            @RequestParam int year,
                            @RequestParam String img_url,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {

        String email = (String) session.getAttribute("email");

        if (email == null) {
            return "redirect:/login";
        }

        subscriptionService.subscribe(email, title, artist, album, year, img_url);

        redirectAttributes.addFlashAttribute("message", "Subscribed successfully!");

        return "redirect:/index";
    }

    @PostMapping("/unsubscribe")
    public String unsubscribe(@RequestParam String song_key,
                              HttpSession session,
                              RedirectAttributes redirectAttributes) {

        String email = (String) session.getAttribute("email");

        if (email == null) {
            return "redirect:/login";
        }

        subscriptionService.unsubscribe(email, song_key);

        redirectAttributes.addFlashAttribute("message", "Unsubscribed!");

        return "redirect:/index";
    }

}
