package org.gaurav.service;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class WatchlistRegistry {
    // stock → users
    private final Map<String, Set<String>> stockToUsersMap = new ConcurrentHashMap<>();

    // user → stocks
    private final Map<String, Set<String>> userToStocksMap = new ConcurrentHashMap<>();

    // Add a stock to user's watchlist
    public void addWatch(String user, String stock) {
        stockToUsersMap
                .computeIfAbsent(stock, k -> ConcurrentHashMap.newKeySet())
                .add(user);

        userToStocksMap
                .computeIfAbsent(user, k -> ConcurrentHashMap.newKeySet())
                .add(stock);
    }

    // Remove a stock from user's watchlist
    public void removeWatch(String user, String stock) {
        Set<String> users = stockToUsersMap.get(stock);
        if (users != null) {
            users.remove(user);
            if (users.isEmpty()) {
                stockToUsersMap.remove(stock);
            }
        }

        Set<String> stocks = userToStocksMap.get(user);
        if (stocks != null) {
            stocks.remove(stock);
            if (stocks.isEmpty()) {
                userToStocksMap.remove(user);
            }
        }
    }

    // ✅ Get all users watching a stock
    public Set<String> getUsersWatching(String stock) {
        return stockToUsersMap.getOrDefault(stock, Collections.emptySet());
    }

    // ✅ Get all stocks a user is watching
    public Set<String> getStocksForUser(String user) {
        return userToStocksMap.getOrDefault(user, Collections.emptySet());
    }

    // ✅ Check if a user is watching any stock
    public boolean isUserWatching(String user) {
        Set<String> stocks = userToStocksMap.get(user);
        return stocks != null && !stocks.isEmpty();
    }

    // Optional: Check if a stock has any subscribers
    public boolean isStockWatched(String stock) {
        Set<String> users = stockToUsersMap.get(stock);
        return users != null && !users.isEmpty();
    }
}
