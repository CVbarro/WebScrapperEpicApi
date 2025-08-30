package com.WebScrapperEpic.service;

import com.WebScrapperEpic.model.Game;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.*;

@Service
public class EpicService {

    @Value("${epic.graphql.endpoint}")
    private String graphqlEndpoint;

    private final RestTemplate restTemplate;

    public EpicService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Game> searchGameByName(String name) {
        String query = buildGraphQLQuery(name);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(query, headers);

        ResponseEntity<Map> response = restTemplate.exchange(graphqlEndpoint, HttpMethod.POST, entity, Map.class);
        Map<String, Object> data = (Map<String, Object>) response.getBody().get("data");
        List<Map<String, Object>> games = (List<Map<String, Object>>) data.get("searchStore");

        List<Game> result = new ArrayList<>();
        for (Map<String, Object> gameData : games) {
            String title = (String) gameData.get("title");
            String price = (String) gameData.get("price");
            String releaseDate = (String) gameData.get("releaseDate");
            result.add(new Game(title, price, releaseDate));
        }
        return result;
    }

    private String buildGraphQLQuery(String name) {
        return "{ \"query\": \"{ searchStore(keywords: \\\"" + name + "\\\") { title price releaseDate } }\" }";
    }
}

