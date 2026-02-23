import java.util.PriorityQueue;

/**
 * LeetCode 295: Find Median from Data Stream
 *
 * APPROACH: Two Heaps (Max-heap for lower half, Min-heap for upper half)
 * - maxHeap stores the smaller half (top = largest of the small half).
 * - minHeap stores the larger half (top = smallest of the large half).
 * - Keep them balanced: maxHeap.size() == minHeap.size() or maxHeap.size() == minHeap.size() + 1.
 * - Median = maxHeap.peek() if odd total, else average of both tops.
 *
 * Time: O(log n) per addNum, O(1) per findMedian
 * Space: O(n)
 */
public class FindMedianFromDataStream {

    private PriorityQueue<Integer> maxHeap; // lower half
    private PriorityQueue<Integer> minHeap; // upper half

    public FindMedianFromDataStream() {
        maxHeap = new PriorityQueue<>((a, b) -> b - a);
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        maxHeap.offer(num);
        minHeap.offer(maxHeap.poll());
        if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }
        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }

    public static void main(String[] args) {
        FindMedianFromDataStream mf = new FindMedianFromDataStream();
        mf.addNum(1); mf.addNum(2);
        System.out.println(mf.findMedian()); // 1.5
        mf.addNum(3);
        System.out.println(mf.findMedian()); // 2.0
    }
}
