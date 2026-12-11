package DS.MISC.a06AllO1DataStructure;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class AllOne {
    private static class Bucket {
        int count;
        Set<String> keys = new HashSet<>();
        Bucket prev, next;
        Bucket(int count) { this.count = count; }
    }

    private final Bucket head = new Bucket(0);              // dummy: before the smallest count
    private final Bucket tail = new Bucket(0);              // dummy: after the largest count
    private final Map<String, Bucket> map = new HashMap<>();   // key → its bucket

    public AllOne() {
        head.next = tail;
        tail.prev = head;
    }

    public void inc(String key) {
        Bucket cur = map.getOrDefault(key, head);         // new key: act as if count 0
        Bucket next = cur.next;
        if (next == tail || next.count != cur.count + 1) {
            next = insertAfter(cur, cur.count + 1);         // no bucket for count + 1 yet
        }
        next.keys.add(key);
        map.put(key, next);
        if (cur != head) removeKey(cur, key);               // leave the old bucket
    }

    public void dec(String key) {
        Bucket cur = map.get(key);
        if (cur.count == 1) {
            map.remove(key);                              // count hits 0: key is gone
        } else {
            Bucket prev = cur.prev;
            if (prev == head || prev.count != cur.count - 1) {
                prev = insertAfter(cur.prev, cur.count - 1);    // no bucket for count - 1 yet
            }
            prev.keys.add(key);
            map.put(key, prev);
        }
        removeKey(cur, key);                                // leave the old bucket
    }

    public String getMaxKey() {
        return tail.prev == head ? "" : tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        return head.next == tail ? "" : head.next.keys.iterator().next();
    }

    private Bucket insertAfter(Bucket b, int count) {
        Bucket n = new Bucket(count);
        n.prev = b;
        n.next = b.next;
        b.next.prev = n;
        b.next = n;
        return n;
    }

    private void removeKey(Bucket b, String key) {
        b.keys.remove(key);
        if (b.keys.isEmpty()) {                             // empty bucket: unlink it
            b.prev.next = b.next;
            b.next.prev = b.prev;
        }
    }
}