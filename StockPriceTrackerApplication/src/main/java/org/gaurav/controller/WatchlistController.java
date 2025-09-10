package org.gaurav.controller;

import org.gaurav.service.WatchlistRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/watchlist")
public class WatchlistController {

    @Autowired
    private WatchlistRegistry watchlistRegistry;

    // ✅ Add stock to current user's watchlist
    @PostMapping("/add")
    public ResponseEntity<String> addToWatchlist(@RequestParam String stock, @RequestParam String principal) {
        String username = principal;
        watchlistRegistry.addWatch(username, stock);
        return ResponseEntity.ok("Stock added to watchlist.");
    }

    // ✅ Remove stock from current user's watchlist
    @DeleteMapping("/remove")
    public ResponseEntity<String> removeFromWatchlist(@RequestParam String stock, @RequestParam String principal) {
        String username = principal;
        watchlistRegistry.removeWatch(username, stock);
        return ResponseEntity.ok("Stock removed from watchlist.");
    }

    // ✅ Get all stocks user is watching
    @GetMapping
    public ResponseEntity<Set<String>> getUserWatchlist(@RequestParam String principal) {
        String username = principal;
        Set<String> watchlist = watchlistRegistry.getStocksForUser(username);
        return ResponseEntity.ok(watchlist);
    }

    // ✅ Optional: Get all users watching a specific stock (admin/debug purpose)
    @GetMapping("/users-watching")
    public ResponseEntity<Set<String>> getUsersWatchingStock(@RequestParam String stock) {
        Set<String> users = watchlistRegistry.getUsersWatching(stock);
        return ResponseEntity.ok(users);
    }

    // ✅ Optional: Check if user is watching anything
    @GetMapping("/is-watching")
    public ResponseEntity<Boolean> isUserWatchingAnything(@RequestParam String principal) {
        String username = principal;
        boolean watching = watchlistRegistry.isUserWatching(username);
        return ResponseEntity.ok(watching);
    }
}