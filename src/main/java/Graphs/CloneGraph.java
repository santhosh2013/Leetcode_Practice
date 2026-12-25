package Graphs;

import java.util.*;

public class CloneGraph {

    static class Node {
        public int val;
        public List<Node> neighbors;
        public Node(int val) {
            this.val = val;
            this.neighbors = new ArrayList<>();
        }
    }

    public static void main(String[] args) {

        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        n1.neighbors.addAll(Arrays.asList(n2, n3));
        n2.neighbors.addAll(Arrays.asList(n1, n3));
        n3.neighbors.addAll(Arrays.asList(n1, n2));

        Solution sol = new Solution();
        Node clone = sol.cloneGraph(n1);

        System.out.println("Original node 1 == Clone? " + (n1 == clone));
        System.out.println("Clone node val: " + clone.val);
        System.out.println("Clone neighbor count: " + clone.neighbors.size());
        System.out.println("First neighbor val: " + clone.neighbors.get(0).val);
    }

    static class Solution {
        private Map<Node, Node> visited = new HashMap<>();

        public Node cloneGraph(Node node) {
            if (node == null) return null;

            if (visited.containsKey(node)) {
                return visited.get(node);
            }

            Node clone = new Node(node.val);
            visited.put(node, clone);

            for (Node neighbor : node.neighbors) {
                clone.neighbors.add(cloneGraph(neighbor));
            }

            return clone;
        }
    }
}

   //133
  //T.C:O(V + E)
 //S.C:O(V)
//DFS + HashMap (original → clone) approach