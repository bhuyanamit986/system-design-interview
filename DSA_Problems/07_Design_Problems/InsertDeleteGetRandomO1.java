import java.util.*;

/**
 * LeetCode 380: Insert Delete GetRandom O(1)
 *
 * APPROACH: ArrayList + HashMap
 * - ArrayList for O(1) random access by index.
 * - HashMap: value → index in list, for O(1) lookup.
 * - Insert: append to list, store index in map.
 * - Delete: swap element with last in list, update map, remove last.
 * - GetRandom: generate random index into the list.
 *
 * Time: O(1) average for all operations
 * Space: O(n)
 */
public class InsertDeleteGetRandomO1 {

    private List<Integer> list;
    private Map<Integer, Integer> valToIdx;
    private Random rand;

    public InsertDeleteGetRandomO1() {
        list = new ArrayList<>();
        valToIdx = new HashMap<>();
        rand = new Random();
    }

    public boolean insert(int val) {
        if (valToIdx.containsKey(val)) return false;
        valToIdx.put(val, list.size());
        list.add(val);
        return true;
    }

    public boolean remove(int val) {
        if (!valToIdx.containsKey(val)) return false;
        int idx = valToIdx.get(val);
        int lastVal = list.get(list.size() - 1);

        list.set(idx, lastVal);
        valToIdx.put(lastVal, idx);

        list.remove(list.size() - 1);
        valToIdx.remove(val);
        return true;
    }

    public int getRandom() {
        return list.get(rand.nextInt(list.size()));
    }

    public static void main(String[] args) {
        InsertDeleteGetRandomO1 set = new InsertDeleteGetRandomO1();
        System.out.println(set.insert(1));  // true
        System.out.println(set.remove(2));  // false
        System.out.println(set.insert(2));  // true
        System.out.println(set.getRandom()); // 1 or 2
        System.out.println(set.remove(1));  // true
        System.out.println(set.insert(2));  // false
        System.out.println(set.getRandom()); // 2
    }
}
