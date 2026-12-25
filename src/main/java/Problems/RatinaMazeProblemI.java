package Problems;

import java.util.ArrayList;

public class RatinaMazeProblemI {

    static class Solution {
        public ArrayList<String> findPath(int[][] mat) {
            int n = mat.length;
            ArrayList<String> ans = new ArrayList<>();
            if (n == 0 || mat[0][0] == 0 || mat[n - 1][n - 1] == 0) return ans;

            boolean[][] vis = new boolean[n][n];
            int[] di = { 1, 0, 0, -1 };
            int[] dj = { 0, -1, 1, 0 };
            solve(0, 0, mat, n, ans, new StringBuilder(), vis, di, dj);
            return ans;
        }

        private void solve(int i, int j, int[][] a, int n, ArrayList<String> ans,
                           StringBuilder move, boolean[][] vis, int[] di, int[] dj) {
            if (i == n - 1 && j == n - 1) { ans.add(move.toString()); return; }

            String dir = "DLRU";
            vis[i][j] = true;
            for (int ind = 0; ind < 4; ind++) {
                int ni = i + di[ind], nj = j + dj[ind];
                if (ni >= 0 && nj >= 0 && ni < n && nj < n && !vis[ni][nj] && a[ni][nj] == 1) {
                    move.append(dir.charAt(ind));
                    solve(ni, nj, a, n, ans, move, vis, di, dj);
                    move.deleteCharAt(move.length() - 1);
                }
            }
            vis[i][j] = false;
        }
    }

    static void run(String label, int[][] m) {
        ArrayList<String> res = new Solution().findPath(m);
        System.out.printf("%-22s -> %s%n", label, res.isEmpty() ? "[-1] (no path)" : res);
    }

    public static void main(String[] args) {
        run("4x4 two paths", new int[][]{
                {1,0,0,0},
                {1,1,0,1},
                {1,1,0,0},
                {0,1,1,1}});                       // [DDRDRR, DRDDRR]

        run("2x2 open", new int[][]{
                {1,1},
                {1,1}});                           // [DR, RD]

        run("2x2 blocked", new int[][]{
                {1,0},
                {0,1}});                           // no path

        run("1x1 open", new int[][]{{1}});     // [""] one empty path

        run("start blocked", new int[][]{
                {0,1},
                {1,1}});                           // no path

        run("3x3 all open", new int[][]{
                {1,1,1},
                {1,1,1},
                {1,1,1}});                         // 12 paths, sorted
    }
}

  //T.C: O(4^(n^2)) worst case
 //S.C: O(n^2)
//Backtracking / DFS with Visited Matrix (4-directional path enumeration) approach