import java.util.*;

/**
 * LeetCode 347: Top K Frequent Elements
 *
 * APPROACH: HashMap + Min-Heap (or Bucket Sort for O(n))
 * - Count frequencies using HashMap.
 * - Use a min-heap of size k. When heap exceeds k, remove the element with lowest frequency.
 * - After processing, heap contains k most frequent elements.
 *
 * Alternative: Bucket sort where index = frequency, O(n) time.
 *
 * Time: O(n log k)   Space: O(n)
 */
public class TopKFrequentElements {

    public int[] topKFrequentHeap(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> freq.get(a) - freq.get(b));

        for (int key : freq.keySet()) {
            minHeap.offer(key);
            if (minHeap.size() > k) minHeap.poll();
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) result[i] = minHeap.poll();
        return result;
    }

    public int[] topKFrequentBucketSort(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int i = 0; i < buckets.length; i++) buckets[i] = new ArrayList<>();

        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            buckets[e.getValue()].add(e.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for (int i = buckets.length - 1; i >= 0 && idx < k; i--) {
            for (int num : buckets[i]) {
                result[idx++] = num;
                if (idx == k) break;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        TopKFrequentElements sol = new TopKFrequentElements();
        System.out.println(Arrays.toString(sol.topKFrequentHeap(new int[]{1,1,1,2,2,3}, 2)));       // [2, 1]
        System.out.println(Arrays.toString(sol.topKFrequentBucketSort(new int[]{1,1,1,2,2,3}, 2))); // [1, 2]
    }
}
