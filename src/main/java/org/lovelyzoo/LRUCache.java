package org.lovelyzoo;

import java.util.*;

class LRUCache {

    Deque<Integer> lruTracker;
    Map<Integer, Integer> cache;
    int capacity;


    public LRUCache(int capacity) {
        this.capacity = capacity;
        lruTracker = new ArrayDeque<>();
        cache = new HashMap<>();
    }

    private void track(int key) {
        lruTracker.removeFirstOccurrence(key);
        lruTracker.push(key);
    }

    public int get(int key) {
        int value = cache.getOrDefault(key, -1);

        if (value != -1) {
            track(key);
        }

        return value;
    }

    public void put(int key, int value) {
        if (cache.remove(key) != null) {
            lruTracker.removeFirstOccurrence(key);
        }

        while(cache.size() > capacity - 1) {
            cache.remove(lruTracker.removeLast());
        }

        cache.put(key, value);
        track(key);
    }
}
