package com.cloudweb.service;

import java.util.List;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;

import com.cloudweb.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import com.cloudweb.repository.SongRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public List<Map<String, Object>> getUserSubscriptions(String email) {
        return subscriptionRepository.getUserSubscriptions(email);
    }

    public void subscribe(String email, String title, String artist, String album, int year, String imgUrl)
    {
        subscriptionRepository.subscribe(email, title, artist, album, year, imgUrl);
    }

    public void unsubscribe(String email, String song_Key)
    {
        subscriptionRepository.unsubscribe(email, song_Key);
    }

}
