/**
 * LeetCode 622: Design Circular Queue
 *
 * APPROACH: Array with front and rear pointers
 * - Use an array of size k.
 * - front points to the first element, rear points to the last.
 * - Use a count to track the number of elements (avoids full vs empty ambiguity).
 * - Advance pointers circularly: (ptr + 1) % k.
 *
 * Time: O(1) for all operations
 * Space: O(k)
 */
public class DesignCircularQueue {

    private int[] data;
    private int front, rear, count, capacity;

    public DesignCircularQueue(int k) {
        data = new int[k];
        capacity = k;
        front = 0;
        rear = -1;
        count = 0;
    }

    public boolean enQueue(int value) {
        if (isFull()) return false;
        rear = (rear + 1) % capacity;
        data[rear] = value;
        count++;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) return false;
        front = (front + 1) % capacity;
        count--;
        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : data[front];
    }

    public int Rear() {
        return isEmpty() ? -1 : data[rear];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == capacity;
    }

    public static void main(String[] args) {
        DesignCircularQueue q = new DesignCircularQueue(3);
        System.out.println(q.enQueue(1)); // true
        System.out.println(q.enQueue(2)); // true
        System.out.println(q.enQueue(3)); // true
        System.out.println(q.enQueue(4)); // false (full)
        System.out.println(q.Rear());     // 3
        System.out.println(q.isFull());   // true
        System.out.println(q.deQueue());  // true
        System.out.println(q.enQueue(4)); // true
        System.out.println(q.Rear());     // 4
    }
}
