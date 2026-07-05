package Graphs;

import java.util.*;

public class PacificAtlanticWaterFlow {

    public static void main(String[] args) {
        int[][] heights = {
                {1, 2, 2, 3, 5},
                {3, 2, 3, 4, 4},
                {2, 4, 5, 3, 1},
                {6, 7, 1, 4, 5},
                {5, 1, 1, 2, 4}
        };

        List<List<Integer>> result = pacificAtlantic(heights);
        System.out.println("Cells flowing to both oceans:");
        for (List<Integer> cell : result) {
            System.out.println("  " + cell);
        }
    }

    public static List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0) return result;

        int rows = heights.length;
        int cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];

        for (int c = 0; c < cols; c++) {
            dfs(heights, pacific, 0, c, rows, cols);
            dfs(heights, atlantic, rows - 1, c, rows, cols);
        }
        for (int r = 0; r < rows; r++) {
            dfs(heights, pacific, r, 0, rows, cols);
            dfs(heights, atlantic, r, cols - 1, rows, cols);
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(Arrays.asList(r, c));
                }
            }
        }
        return result;
    }

    private static void dfs(int[][] heights, boolean[][] ocean,
                            int r, int c, int rows, int cols) {
        ocean[r][c] = true;

        int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        for (int[] dir : directions) {
            int nr = r + dir[0];
            int nc = c + dir[1];

            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                    && !ocean[nr][nc]
                    && heights[nr][nc] >= heights[r][c]) {
                dfs(heights, ocean, nr, nc, rows, cols);
            }
        }
    }
}

   //417
  //T.C:O(m·n)
 //S.C:O(m·n)
//Reverse DFS from Ocean Borders approach