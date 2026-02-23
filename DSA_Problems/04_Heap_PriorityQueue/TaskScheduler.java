import java.util.*;

/**
 * LeetCode 621: Task Scheduler
 *
 * APPROACH: Greedy with Max-Heap + Cooldown Queue
 * - Count task frequencies. Use max-heap to always schedule the most frequent task.
 * - After scheduling a task, put it in a cooldown queue with its available time.
 * - When a task's cooldown expires, push it back to the heap.
 * - If heap is empty and cooldown queue has items, time advances (idle slot).
 *
 * Alternative formula: result = (maxFreq - 1) * (n + 1) + countOfMaxFreq, then max with total tasks.
 *
 * Time: O(totalTasks)   Space: O(26) = O(1)
 */
public class TaskScheduler {

    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int f : freq) {
            if (f > 0) maxHeap.offer(f);
        }

        Queue<int[]> cooldown = new LinkedList<>(); // [remaining_count, available_time]
        int time = 0;

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {
            time++;

            if (!maxHeap.isEmpty()) {
                int count = maxHeap.poll() - 1;
                if (count > 0) cooldown.offer(new int[]{count, time + n});
            }

            if (!cooldown.isEmpty() && cooldown.peek()[1] == time) {
                maxHeap.offer(cooldown.poll()[0]);
            }
        }

        return time;
    }

    public int leastIntervalFormula(char[] tasks, int n) {
        int[] freq = new int[26];
        int maxFreq = 0;
        for (char t : tasks) {
            freq[t - 'A']++;
            maxFreq = Math.max(maxFreq, freq[t - 'A']);
        }

        int maxCount = 0;
        for (int f : freq) {
            if (f == maxFreq) maxCount++;
        }

        return Math.max(tasks.length, (maxFreq - 1) * (n + 1) + maxCount);
    }

    public static void main(String[] args) {
        TaskScheduler sol = new TaskScheduler();
        System.out.println(sol.leastInterval(new char[]{'A','A','A','B','B','B'}, 2));   // 8
        System.out.println(sol.leastIntervalFormula(new char[]{'A','A','A','B','B','B'}, 2)); // 8
        System.out.println(sol.leastInterval(new char[]{'A','A','A','B','B','B'}, 0));   // 6
    }
}
