import java.util.*;

/**
 * LeetCode 981: Time Based Key-Value Store
 *
 * APPROACH: HashMap + TreeMap (or Binary Search on sorted list)
 * - Map each key to a TreeMap<timestamp, value>.
 * - set(): store value at timestamp.
 * - get(key, timestamp): use floorKey(timestamp) to find the largest timestamp <= given.
 *
 * Since timestamps are strictly increasing per key, we can also use a list + binary search.
 *
 * Time: set O(log n), get O(log n)
 * Space: O(n)
 */
public class TimeBasedKeyValueStore {

    private Map<String, TreeMap<Integer, String>> store;

    public TimeBasedKeyValueStore() {
        store = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        if (!store.containsKey(key)) return "";
        TreeMap<Integer, String> timeMap = store.get(key);
        Map.Entry<Integer, String> entry = timeMap.floorEntry(timestamp);
        return entry == null ? "" : entry.getValue();
    }

    public static void main(String[] args) {
        TimeBasedKeyValueStore kv = new TimeBasedKeyValueStore();
        kv.set("foo", "bar", 1);
        System.out.println(kv.get("foo", 1));  // "bar"
        System.out.println(kv.get("foo", 3));  // "bar"
        kv.set("foo", "bar2", 4);
        System.out.println(kv.get("foo", 4));  // "bar2"
        System.out.println(kv.get("foo", 5));  // "bar2"
    }
}
