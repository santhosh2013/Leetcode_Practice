package Problems;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class RottingOranges {

    static class Solution {
        public int orangesRotting(int[][] grid) {
            if (grid == null || grid.length == 0) return 0;
            int rows = grid.length, cols = grid[0].length;
            Queue<int[]> queue = new LinkedList<>();
            int totalOranges = 0;

            for (int i = 0; i < rows; i++)
                for (int j = 0; j < cols; j++) {
                    if (grid[i][j] == 2) queue.offer(new int[]{i, j});
                    if (grid[i][j] != 0) totalOranges++;
                }
            if (totalOranges == 0) return 0;

            int minutes = 0, processed = 0;
            int[] dx = {0, 0, 1, -1}, dy = {1, -1, 0, 0};

            while (!queue.isEmpty()) {
                int size = queue.size();
                processed += size;
                for (int i = 0; i < size; i++) {
                    int[] p = queue.poll();
                    for (int j = 0; j < 4; j++) {
                        int x = p[0] + dx[j], y = p[1] + dy[j];
                        if (x < 0 || y < 0 || x >= rows || y >= cols
                                || grid[x][y] == 0 || grid[x][y] == 2) continue;
                        grid[x][y] = 2;
                        queue.offer(new int[]{x, y});
                    }
                }
                if (!queue.isEmpty()) minutes++;
            }
            return totalOranges == processed ? minutes : -1;
        }
    }

    static int[][] copy(int[][] g) {
        int[][] c = new int[g.length][];
        for (int i = 0; i < g.length; i++) c[i] = g[i].clone();
        return c;
    }

    static void run(String label, int[][] grid, int expected) {
        int got = new Solution().orangesRotting(copy(grid));
        System.out.printf("%-28s -> %-4d (expected %-4d) %s%n",
                label, got, expected, got == expected ? "✓" : "✗ MISMATCH");
        for (int[] row : grid) System.out.println("      " + Arrays.toString(row));
    }

    public static void main(String[] args) {
        run("LC sample 1",          new int[][]{{2,1,1},{1,1,0},{0,1,1}}, 4);
        run("LC sample 2 (blocked)",new int[][]{{2,1,1},{0,1,1},{1,0,1}}, -1);
        run("LC sample 3 (no fresh)",new int[][]{{0,2}}, 0);
        run("all empty",            new int[][]{{0,0},{0,0}}, 0);
        run("all fresh, no rotten", new int[][]{{1,1},{1,1}}, -1);
        run("all rotten already",   new int[][]{{2,2},{2,2}}, 0);
        run("single fresh isolated",new int[][]{{2,0,1}}, -1);
        run("long chain",           new int[][]{{2,1,1,1,1}}, 4);
        run("two sources meet",     new int[][]{{2,1,1,1,2}}, 2);
        run("single cell fresh",    new int[][]{{1}}, -1);
        run("single cell rotten",   new int[][]{{2}}, 0);
        run("single cell empty",    new int[][]{{0}}, 0);
    }
}

   //994
  //T.C: O(r × c)
 //S.C: O(r × c)
//Multi-Source BFS with Level-Order Time Tracking approach

