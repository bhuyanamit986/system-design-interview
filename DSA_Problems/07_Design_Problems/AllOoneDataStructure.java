import java.util.*;

/**
 * LeetCode 432: All O`one Data Structure
 *
 * APPROACH: Doubly Linked List of Buckets + HashMap
 * - Each bucket node holds a count and a set of keys with that count.
 * - HashMap maps key → its bucket node.
 * - Linked list is sorted by count (ascending from head to tail sentinel).
 * - inc(): move key to count+1 bucket (create if needed).
 * - dec(): move key to count-1 bucket (create if needed), remove if count reaches 0.
 * - getMaxKey(): from the tail side.
 * - getMinKey(): from the head side.
 *
 * Time: O(1) for all operations
 * Space: O(n)
 */
public class AllOoneDataStructure {

    private static class Bucket {
        int count;
        Set<String> keys;
        Bucket prev, next;

        Bucket(int count) {
            this.count = count;
            this.keys = new LinkedHashSet<>();
        }
    }

    private final Bucket head, tail;
    private final Map<String, Bucket> keyToBucket;

    public AllOoneDataStructure() {
        head = new Bucket(Integer.MIN_VALUE);
        tail = new Bucket(Integer.MAX_VALUE);
        head.next = tail;
        tail.prev = head;
        keyToBucket = new HashMap<>();
    }

    public void inc(String key) {
        if (keyToBucket.containsKey(key)) {
            Bucket current = keyToBucket.get(key);
            int newCount = current.count + 1;
            Bucket next = current.next;
            if (next.count != newCount) {
                next = insertBucketAfter(current, newCount);
            }
            next.keys.add(key);
            keyToBucket.put(key, next);
            current.keys.remove(key);
            if (current.keys.isEmpty()) removeBucket(current);
        } else {
            Bucket first = head.next;
            if (first.count != 1) {
                first = insertBucketAfter(head, 1);
            }
            first.keys.add(key);
            keyToBucket.put(key, first);
        }
    }

    public void dec(String key) {
        if (!keyToBucket.containsKey(key)) return;

        Bucket current = keyToBucket.get(key);
        current.keys.remove(key);

        if (current.count == 1) {
            keyToBucket.remove(key);
        } else {
            int newCount = current.count - 1;
            Bucket prev = current.prev;
            if (prev.count != newCount) {
                prev = insertBucketAfter(current.prev, newCount);
            }
            prev.keys.add(key);
            keyToBucket.put(key, prev);
        }

        if (current.keys.isEmpty()) removeBucket(current);
    }

    public String getMaxKey() {
        if (tail.prev == head) return "";
        return tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        if (head.next == tail) return "";
        return head.next.keys.iterator().next();
    }

    private Bucket insertBucketAfter(Bucket prev, int count) {
        Bucket newBucket = new Bucket(count);
        newBucket.next = prev.next;
        newBucket.prev = prev;
        prev.next.prev = newBucket;
        prev.next = newBucket;
        return newBucket;
    }

    private void removeBucket(Bucket bucket) {
        bucket.prev.next = bucket.next;
        bucket.next.prev = bucket.prev;
    }

    public static void main(String[] args) {
        AllOoneDataStructure ds = new AllOoneDataStructure();
        ds.inc("hello");
        ds.inc("hello");
        System.out.println(ds.getMaxKey()); // "hello"
        System.out.println(ds.getMinKey()); // "hello"
        ds.inc("leet");
        System.out.println(ds.getMaxKey()); // "hello"
        System.out.println(ds.getMinKey()); // "leet"
        ds.inc("leet");
        ds.inc("leet");
        System.out.println(ds.getMaxKey()); // "leet"
    }
}
