package com.ai.orchestrator.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class AiClientService {

    @Value("${ai.hf.url}")
    private String url;

    @Value("${ai.hf.key}")
    private String apiKey;

    public String ask(List<Map<String, String>> messages) {

        System.out.println("----- HF ROUTER REQUEST START -----");
        System.out.println("URL: " + url);

        try {

            RestTemplate restTemplate = new RestTemplate();

            StringBuilder prompt = new StringBuilder();
            for (Map<String, String> msg : messages) {
                prompt.append(msg.get("role"))
                      .append(": ")
                      .append(msg.get("content"))
                      .append("\n");
            }

            Map<String, Object> body = new HashMap<>();
            body.put("inputs", prompt.toString());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(body, headers);

            ResponseEntity<List> response =
                    restTemplate.postForEntity(url, entity, List.class);

            System.out.println("Response Status: " + response.getStatusCode());
            System.out.println("Raw Response: " + response.getBody());

            if (response.getBody() == null || response.getBody().isEmpty()) {
                return "[HF ERROR → Empty response]";
            }

            Map first = (Map) response.getBody().get(0);

            Object generatedText = first.get("generated_text");

            if (generatedText == null) {
                return "[HF ERROR → No generated_text field]";
            }

            System.out.println("----- HF ROUTER REQUEST END -----");

            return generatedText.toString();

        } catch (Exception e) {

            System.out.println("----- HF ROUTER ERROR -----");
            e.printStackTrace();
            return "[HF ERROR → " + e.getMessage() + "]";
        }
    }
}
