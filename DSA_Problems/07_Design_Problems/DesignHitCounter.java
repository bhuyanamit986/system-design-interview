import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 362: Design Hit Counter
 *
 * APPROACH: Queue (or circular array)
 * - Store timestamps of hits in a queue.
 * - getHits(timestamp): remove all hits older than (timestamp - 300) from the front.
 * - Return queue size.
 *
 * For high throughput: use a circular array of size 300 with [timestamp, count] pairs.
 *
 * Time: hit O(1), getHits O(n) amortized with queue, O(300) with circular array
 * Space: O(n) or O(300)
 */
public class DesignHitCounter {

    // Approach 1: Queue-based
    private Deque<Integer> queue;

    public DesignHitCounter() {
        queue = new ArrayDeque<>();
    }

    public void hit(int timestamp) {
        queue.offerLast(timestamp);
    }

    public int getHits(int timestamp) {
        while (!queue.isEmpty() && queue.peekFirst() <= timestamp - 300) {
            queue.pollFirst();
        }
        return queue.size();
    }

    // Approach 2: Circular array for O(1) getHits
    static class HitCounterOptimized {
        private final int[] times = new int[300];
        private final int[] hits = new int[300];

        public void hit(int timestamp) {
            int idx = timestamp % 300;
            if (times[idx] != timestamp) {
                times[idx] = timestamp;
                hits[idx] = 1;
            } else {
                hits[idx]++;
            }
        }

        public int getHits(int timestamp) {
            int total = 0;
            for (int i = 0; i < 300; i++) {
                if (timestamp - times[i] < 300) {
                    total += hits[i];
                }
            }
            return total;
        }
    }

    public static void main(String[] args) {
        DesignHitCounter counter = new DesignHitCounter();
        counter.hit(1);
        counter.hit(2);
        counter.hit(3);
        System.out.println(counter.getHits(4));   // 3
        counter.hit(300);
        System.out.println(counter.getHits(300)); // 4
        System.out.println(counter.getHits(301)); // 3 (hit at 1 expired)
    }
}
