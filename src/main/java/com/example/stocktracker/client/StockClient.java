package com.example.stocktracker.client;

import com.example.stocktracker.dto.AlphaVantageResponse;
import com.example.stocktracker.dto.StockHistoryResponse;
import com.example.stocktracker.dto.StockOverviewResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@RequiredArgsConstructor
public class StockClient {

    private final RestTemplate restTemplate;

    @Value("${alpha.vantage.base.url}")
    private String baseUrl;

    @Value("${alpha.vantage.api.key}")
    private String apiKey;

    public AlphaVantageResponse getStockQuote(String symbol) {

        String url = UriComponentsBuilder.fromUriString(baseUrl)
                .queryParam("function", "GLOBAL_QUOTE")
                .queryParam("symbol", symbol)
                .queryParam("apikey", apiKey)
                .toUriString();

        return restTemplate.getForObject(url, AlphaVantageResponse.class);
    }

    public StockOverviewResponse getStockOverview(String symbol) {

        String url = UriComponentsBuilder.fromUriString(baseUrl)
                .queryParam("function", "OVERVIEW")
                .queryParam("symbol", symbol)
                .queryParam("apikey", apiKey)
                .toUriString();

        return restTemplate.getForObject(url, StockOverviewResponse.class);
    }

    public StockHistoryResponse getStockHistory(String symbol) {

        String url = UriComponentsBuilder.fromUriString(baseUrl)
                .queryParam("function", "TIME_SERIES_DAILY")
                .queryParam("symbol", symbol)
                .queryParam("apikey", apiKey)
                .toUriString();

        return restTemplate.getForObject(url, StockHistoryResponse.class);
    }
}
