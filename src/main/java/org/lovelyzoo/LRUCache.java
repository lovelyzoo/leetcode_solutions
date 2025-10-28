package org.lovelyzoo;

import java.util.*;

// 146. LRU Cache
// N.B. this solution fails the timed check. This is likely due to the removeFirstOccurrence call within track

// The generally accepted solution is to implement cache entries as linked list members. When an individual entry is put
// in the cache, the last entry in the list is removed and then the new entry is added to the beginning of the linked
// list. Additionally, cache entries are stored in a hashmap. This hashmap is consulted to get the cache entry. Upon
// obtaining a cache entry, it is promoted to the beginning of the linked list.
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
