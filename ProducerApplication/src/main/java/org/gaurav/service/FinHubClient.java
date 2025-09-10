package org.gaurav.service;

import org.gaurav.pojo.StockPriceResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class FinHubClient {

    private final WebClient webClinet;
    private static final String BASE_URL = "https://finnhub.io/api/v1/quote";
    public FinHubClient() {
        this.webClinet = WebClient.builder()
                .baseUrl("https://finnhub.io/api/v1")
                .build();
    }

    public StockPriceResponse getStockDetails(String symbol, String apiKey) {
        return webClinet.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/quote")
                        .queryParam("symbol", symbol)
                        .queryParam("token", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(StockPriceResponse.class)
                .block(); // BLOCKING here — control will wait
    }









}
