package com.example.stocktracker.controller;

import com.example.stocktracker.dto.DailyStockResponse;
import com.example.stocktracker.dto.FavoriteStockRequest;
import com.example.stocktracker.dto.StockOverviewResponse;
import com.example.stocktracker.dto.StockResponse;
import com.example.stocktracker.entity.FavoriteStock;
import com.example.stocktracker.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/stocks")
public class StockController {

    private final StockService stockService;

    @Autowired
    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @GetMapping("/{stockSymbol}")
    public StockResponse getStock(@PathVariable String stockSymbol)
    {
        return stockService.getStockForSymbol(stockSymbol.toUpperCase());
    }

    @GetMapping("/{stockSymbol}/overview")
    public StockOverviewResponse getStockOverview(@PathVariable String stockSymbol)
    {
        return stockService.getStockOverviewForSymbol(stockSymbol.toUpperCase());
    }

    @GetMapping("/{stockSymbol}/history")
    public List<DailyStockResponse> getStockHistory(
            @PathVariable String stockSymbol,
            @RequestParam(defaultValue = "30") int days
    )
    {
        return stockService.getStockHistory(stockSymbol.toUpperCase(), days);
    }

    @PostMapping("/favorites")
    public ResponseEntity<FavoriteStock> saveFavoriteStock(@RequestBody FavoriteStockRequest request) {
        final FavoriteStock saved = stockService.addFavorite(request.getSymbol());
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/favorites")
    public List<StockResponse> getFavoritesWithPrices() {
        return stockService.getFavoritesWithLivePrices();
    }
}
