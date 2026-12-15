package DS.Queue.LFUCache;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class LFUCache {

    private final int capacity;
    private int minFreq = 0;
    private final Map<Integer, Integer> values = new HashMap<>();                 // key → value
    private final Map<Integer, Integer> freq = new HashMap<>();                   // key → use count
    private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>(); // count → keys, oldest first

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!values.containsKey(key)) return -1;
        touch(key);
        return values.get(key);
    }

    public void put(int key, int value) {
        if (capacity == 0) return;

        if (values.containsKey(key)) {          // existing key: update value, count as a use
            values.put(key, value);
            touch(key);
            return;
        }

        if (values.size() == capacity) {        // full: evict least frequent, oldest among ties
            LinkedHashSet<Integer> lowest = buckets.get(minFreq);
            int evict = lowest.iterator().next();
            lowest.remove(evict);
            if (lowest.isEmpty()) buckets.remove(minFreq);
            values.remove(evict);
            freq.remove(evict);
        }

        values.put(key, value);                 // new key starts at frequency 1
        freq.put(key, 1);
        buckets.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
        minFreq = 1;
    }

    // Move key from bucket f to bucket f+1
    private void touch(int key) {
        int f = freq.get(key);
        freq.put(key, f + 1);

        LinkedHashSet<Integer> set = buckets.get(f);
        set.remove(key);
        if (set.isEmpty()) {
            buckets.remove(f);
            if (minFreq == f) minFreq = f + 1;  // that was the lowest bucket and it's now empty
        }
        buckets.computeIfAbsent(f + 1, k -> new LinkedHashSet<>()).add(key);  // goes to the end = most recent
    }
}