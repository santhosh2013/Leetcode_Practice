package Problems;

import java.util.*;

public class MColoringProblem {

    public static void main(String[] args) {
        // Triangle 0-1-2 plus pendant 3
        List<Integer>[] g1 = build(4, new int[][]{{0,1},{0,2},{1,2},{1,3}});
        run("Triangle+pendant, m=3", g1, 3);
        run("Triangle+pendant, m=2", build(4, new int[][]{{0,1},{0,2},{1,2},{1,3}}), 2);

        // Square 0-1-2-3-0 (bipartite → 2 colors suffice)
        run("Cycle C4, m=2", build(4, new int[][]{{0,1},{1,2},{2,3},{3,0}}), 2);

        // Odd cycle C5 (needs 3)
        run("Cycle C5, m=2", build(5, new int[][]{{0,1},{1,2},{2,3},{3,4},{4,0}}), 2);
        run("Cycle C5, m=3", build(5, new int[][]{{0,1},{1,2},{2,3},{3,4},{4,0}}), 3);

        // Complete graph K4
        run("K4, m=3", build(4, new int[][]{{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}}), 3);
        run("K4, m=4", build(4, new int[][]{{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}}), 4);

        // Edge cases
        run("No edges, m=1", build(3, new int[][]{}), 1);
        run("Single node, m=1", build(1, new int[][]{}), 1);
    }

    static boolean graphColoring(List<Integer>[] G, int[] color, int m) {
        return solve(0, G, color, G.length, m);
    }

    static boolean solve(int node, List<Integer>[] G, int[] color, int n, int m) {
        if (node == n) return true;                 // all nodes colored

        for (int i = 1; i <= m; i++) {              // colors 1..m
            if (isSafe(node, G, color, i)) {
                color[node] = i;                    // choose
                if (solve(node + 1, G, color, n, m)) return true;
                color[node] = 0;                    // un-choose
            }
        }
        return false;                               // no color fits
    }

    static boolean isSafe(int node, List<Integer>[] G, int[] color, int col) {
        for (int nb : G[node]) {
            if (color[nb] == col) return false;     // 0 never equals col
        }
        return true;
    }

    // ===== helpers =====
    @SuppressWarnings("unchecked")
    static List<Integer>[] build(int n, int[][] edges) {
        List<Integer>[] g = new List[n];
        for (int i = 0; i < n; i++) g[i] = new ArrayList<>();
        for (int[] e : edges) { g[e[0]].add(e[1]); g[e[1]].add(e[0]); }
        return g;
    }

    static void run(String label, List<Integer>[] g, int m) {
        int[] color = new int[g.length];
        boolean ok = graphColoring(g, color, m);
        System.out.printf("%-26s → %-5s %s%n", label, ok,
                ok ? Arrays.toString(color) + "  valid=" + verify(g, color) : "");
    }

    /** independently confirms no edge joins two equal colors */
    static boolean verify(List<Integer>[] g, int[] color) {
        for (int u = 0; u < g.length; u++) {
            if (color[u] == 0) return false;
            for (int v : g[u]) if (color[u] == color[v]) return false;
        }
        return true;
    }
}

  //T.C:O(mⁿ × n)
 //S.C:O(n)
//Backtracking: color node, recurse, uncolor on failure approach