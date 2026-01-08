package com.pokedex.util;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Cache {
    private static final long TTL_SECONDS = 300; // 5 minutes
    private static final int MAX_ENTRIES = 100;

    private static class CacheEntry {
        String data;
        long timestamp;

        CacheEntry(String data) {
            this.data = data;
            this.timestamp = Instant.now().getEpochSecond();
        }
    }

    private final Map<String, CacheEntry> store = new ConcurrentHashMap<>();

    public String get(String key) {
        if (!store.containsKey(key)) return null;
        
        CacheEntry entry = store.get(key);
        if (Instant.now().getEpochSecond() - entry.timestamp > TTL_SECONDS) {
            store.remove(key);
            return null;
        }
        return entry.data;
    }

    public void put(String key, String value) {
        if (store.size() >= MAX_ENTRIES) {
            // clear simple strategy: clear half or just clear all
            // For simplicity: clear all
            store.clear();
        }
        store.put(key, new CacheEntry(value));
    }
}
