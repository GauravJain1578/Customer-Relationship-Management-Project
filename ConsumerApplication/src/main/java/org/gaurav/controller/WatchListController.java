package org.gaurav.controller;

import org.gaurav.service.WatchListRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/watchlist")
public class WatchListController {

    @Autowired
    private WatchListRegistry watchlistRegistry;

    @PostMapping("/{userId}/subscribe/{stock}")
    public String subscribeStock(@PathVariable String userId, @PathVariable String stock) {
        watchlistRegistry.addStock(userId, stock.toUpperCase());
        return "Subscribed to " + stock;
    }

    @DeleteMapping("/{userId}/unsubscribe/{stock}")
    public String unsubscribeStock(@PathVariable String userId, @PathVariable String stock) {
        watchlistRegistry.removeStock(userId, stock.toUpperCase());
        return "Unsubscribed from " + stock;
    }

    @GetMapping("/{userId}")
    public Set<String> getUserWatchlist(@PathVariable String userId) {
        return watchlistRegistry.getUserWatchlist(userId);
    }
}
