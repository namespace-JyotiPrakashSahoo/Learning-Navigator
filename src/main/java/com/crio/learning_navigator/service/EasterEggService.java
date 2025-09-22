package com.crio.learning_navigator.service;

import com.crio.learning_navigator.dto.EasterEggResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EasterEggService {
    private static final String NUMBERS_API_URL = "http://numbersapi.com/";

    public EasterEggResponse getNumberFact(String number) {
        // RestTemplate restTemplate = new RestTemplate();
        // String url = NUMBERS_API_URL + number;
        // String fact = restTemplate.getForObject(url, String.class);
        String fact = "new Fact";

        return new EasterEggResponse("Great! You have found the hidden number fact ", fact+".");
    }
}
