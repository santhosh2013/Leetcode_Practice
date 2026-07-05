package Graphs;

public class GraphValidTree {

    public static void main(String[] args) {
        System.out.println("Test 1: " +
                validTree(5, new int[][]{{0,1},{0,2},{0,3},{1,4}}));

        System.out.println("Test 2: " +
                validTree(5, new int[][]{{0,1},{1,2},{2,3},{1,3},{1,4}}));

        System.out.println("Test 3: " +
                validTree(4, new int[][]{{0,1},{2,3}}));
    }

    public static boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;

        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        for (int[] edge : edges) {
            if (!union(parent, rank, edge[0], edge[1])) {
                return false;
            }
        }

        return true;
    }

    private static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private static boolean union(int[] parent, int[] rank, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if (rootA == rootB) return false;

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
        return true;
    }
}

   //
  //T.C:O(V + E·α) ≈ O(V + E)
 //S.C:O(V)
//Union-Find (n−1 edges + no cycle) approach