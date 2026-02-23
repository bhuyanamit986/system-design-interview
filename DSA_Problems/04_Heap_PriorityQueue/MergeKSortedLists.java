import java.util.PriorityQueue;

/**
 * LeetCode 23: Merge K Sorted Lists
 *
 * APPROACH: Min-Heap
 * - Add the head of each list to a min-heap.
 * - Poll the smallest node, add it to the result, and push its next node.
 * - Repeat until heap is empty.
 *
 * Time: O(N log k)  where N = total nodes, k = number of lists
 * Space: O(k) for the heap
 */
public class MergeKSortedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            (a, b) -> a.val - b.val);

        for (ListNode head : lists) {
            if (head != null) minHeap.offer(head);
        }

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();
            current.next = smallest;
            current = current.next;
            if (smallest.next != null) minHeap.offer(smallest.next);
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        MergeKSortedLists sol = new MergeKSortedLists();

        ListNode l1 = new ListNode(1); l1.next = new ListNode(4); l1.next.next = new ListNode(5);
        ListNode l2 = new ListNode(1); l2.next = new ListNode(3); l2.next.next = new ListNode(4);
        ListNode l3 = new ListNode(2); l3.next = new ListNode(6);

        ListNode result = sol.mergeKLists(new ListNode[]{l1, l2, l3});
        StringBuilder sb = new StringBuilder();
        while (result != null) { sb.append(result.val).append(" -> "); result = result.next; }
        sb.append("null");
        System.out.println(sb); // 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6 -> null
    }
}
