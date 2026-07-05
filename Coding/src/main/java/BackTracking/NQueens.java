package BackTracking;

import java.util.*;

public class NQueens {

    public static void main(String[] args) {
        int n = 4;
        List<List<String>> solutions = solveNQueens(n);

        System.out.println(n + "-Queens has " + solutions.size() + " solutions:\n");
        int count = 1;
        for (List<String> board : solutions) {
            System.out.println("Solution " + count++ + ":");
            for (String row : board) {
                System.out.println("  " + row);
            }
            System.out.println();
        }
    }

    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        Set<Integer> cols = new HashSet<>();
        Set<Integer> diag1 = new HashSet<>();
        Set<Integer> diag2 = new HashSet<>();
        int[] queens = new int[n];
        backtrack(0, n, queens, cols, diag1, diag2, result);
        return result;
    }

    private static void backtrack(int row, int n, int[] queens,
                                  Set<Integer> cols, Set<Integer> diag1, Set<Integer> diag2,
                                  List<List<String>> result) {
        if (row == n) {
            result.add(buildBoard(queens, n));
            return;
        }

        for (int col = 0; col < n; col++) {
            int d1 = row - col;
            int d2 = row + col;

            if (cols.contains(col) || diag1.contains(d1) || diag2.contains(d2)) {
                continue;
            }

            queens[row] = col;
            cols.add(col); diag1.add(d1); diag2.add(d2);
            backtrack(row + 1, n, queens, cols, diag1, diag2, result);
            cols.remove(col); diag1.remove(d1); diag2.remove(d2);
        }
    }

    private static List<String> buildBoard(int[] queens, int n) {
        List<String> board = new ArrayList<>();
        for (int row = 0; row < n; row++) {
            char[] line = new char[n];
            Arrays.fill(line, '.');
            line[queens[row]] = 'Q';
            board.add(new String(line));
        }
        return board;
    }
}

   //51
  //T.C:O(n!)
 //S.C:O(n)
//Backtracking with Column/Diagonal Sets approach