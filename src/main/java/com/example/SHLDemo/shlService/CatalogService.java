package com.example.SHLDemo.shlService;

import com.example.SHLDemo.model.CatalogItem;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CatalogService {

    private static final String CATALOG_URL = "https://tcp-us-prod-rnd.shl.com/voiceRater/shl-ai-hiring/shl_product_catalog.json";

    public List<CatalogItem> fetchIndividualTestSolutions() {
        RestTemplate restTemplate = new RestTemplate();
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // Fetch JSON data from the URL
            String jsonData = restTemplate.getForObject(CATALOG_URL, String.class);

            // Parse JSON into a list of CatalogItem
            List<CatalogItem> catalog = objectMapper.readValue(jsonData, new TypeReference<List<CatalogItem>>() {});

            // Filter for Individual Test Solutions
            return catalog.stream()
                    .filter(item -> "Individual Test Solutions".equals(item.getCategory()))
                    .collect(Collectors.toList());

        } catch (IOException e) {
            throw new RuntimeException("Failed to fetch or parse catalog data", e);
        }
    }
}
