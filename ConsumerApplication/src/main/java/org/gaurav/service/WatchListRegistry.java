package org.gaurav.service;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class WatchListRegistry {

    // Mapping: sessionId -> Set of stock symbols
    private final Map<String, Set<String>> userWatchlists = new ConcurrentHashMap<>();

    public void addStock(String userId, String stockSymbol) {
        Set<String> watchlist = userWatchlists.get(userId);
        if (watchlist == null) {
            Set<String> newWatchlist = ConcurrentHashMap.newKeySet();
            watchlist = userWatchlists.putIfAbsent(userId, newWatchlist);
            if (watchlist == null) {
                watchlist = newWatchlist;
            }
        }
        watchlist.add(stockSymbol);
    }





    public Set<String> getUserWatchlist(String userId) {
        Set<String> watchlist = userWatchlists.get(userId);
        if (watchlist == null) {
            return Collections.emptySet();
        }
        return new HashSet<>(watchlist); // defensive copy
    }


    public void removeStock(String userId, String stockSymbol) {
        Set<String> stocks = userWatchlists.get(userId);
        if (stocks != null) {
            stocks.remove(stockSymbol);
        }
    }

    public Map<String, Set<String>> getAllWatchlists() {
        return userWatchlists;
    }
}
