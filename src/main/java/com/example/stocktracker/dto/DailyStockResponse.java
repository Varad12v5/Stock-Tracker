package com.example.stocktracker.dto;

public record DailyStockResponse(
        String date,
        double open,
        double high,
        double low,
        double close,
        long volume
) {
}
