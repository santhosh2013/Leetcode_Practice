package Graphs;

public class NumberofConnectedComponents {

    public static void main(String[] args) {
        System.out.println("Test 1: " +
                countComponents(5, new int[][]{{0,1},{1,2},{3,4}}));
        System.out.println("Test 2: " +
                countComponents(5, new int[][]{{0,1},{1,2},{2,3},{3,4}}));
    }

    public static int countComponents(int n, int[][] edges) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        int components = n;
        for (int[] edge : edges) {
            if (union(parent, rank, edge[0], edge[1])) {
                components--;
            }
        }
        return components;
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
//Union-Find (Disjoint Set Union) approach