import java.util.*;

/**
 * LeetCode 133: Clone Graph
 *
 * APPROACH: BFS + HashMap for old→new node mapping
 * - Use a HashMap to map original node → cloned node.
 * - BFS from the starting node. For each neighbor:
 *   - If not cloned yet, create clone and add to queue.
 *   - Add the cloned neighbor to the current clone's neighbor list.
 *
 * Time: O(V + E)   Space: O(V)
 */
public class CloneGraph {

    static class Node {
        public int val;
        public List<Node> neighbors;
        public Node(int val) {
            this.val = val;
            this.neighbors = new ArrayList<>();
        }
    }

    public Node cloneGraph(Node node) {
        if (node == null) return null;

        Map<Node, Node> cloned = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();

        cloned.put(node, new Node(node.val));
        queue.offer(node);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            for (Node neighbor : curr.neighbors) {
                if (!cloned.containsKey(neighbor)) {
                    cloned.put(neighbor, new Node(neighbor.val));
                    queue.offer(neighbor);
                }
                cloned.get(curr).neighbors.add(cloned.get(neighbor));
            }
        }

        return cloned.get(node);
    }

    public static void main(String[] args) {
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3), n4 = new Node(4);
        n1.neighbors.addAll(Arrays.asList(n2, n4));
        n2.neighbors.addAll(Arrays.asList(n1, n3));
        n3.neighbors.addAll(Arrays.asList(n2, n4));
        n4.neighbors.addAll(Arrays.asList(n1, n3));

        CloneGraph sol = new CloneGraph();
        Node clone = sol.cloneGraph(n1);
        System.out.println("Cloned node val: " + clone.val + ", neighbors: "
            + clone.neighbors.get(0).val + ", " + clone.neighbors.get(1).val);
    }
}
