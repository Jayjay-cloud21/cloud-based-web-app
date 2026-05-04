package com.cloudweb.controller;

import com.cloudweb.service.SubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SubscriptionApiController {

    private final SubscriptionService subscriptionService;

    public SubscriptionApiController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @GetMapping("/subscriptions")
    public List<Map<String, Object>> getSubscriptions(@RequestParam String email) {
        return subscriptionService.getUserSubscriptions(email);
    }

    @PostMapping("/subscribe")
    public ResponseEntity<?> subscribe(@RequestBody Map<String, Object> body) {

        subscriptionService.subscribe(
                (String) body.get("email"),
                (String) body.get("title"),
                (String) body.get("artist"),
                (String) body.get("album"),
                (Integer) body.get("year"),
                (String) body.get("img_url")
        );

        return ResponseEntity.ok("Subscribed");
    }

    @PostMapping("/unsubscribe")
    public ResponseEntity<?> unsubscribe(@RequestBody Map<String, String> body) {

        subscriptionService.unsubscribe(
                body.get("email"),
                body.get("song_key")
        );

        return ResponseEntity.ok("Unsubscribed");
    }
}