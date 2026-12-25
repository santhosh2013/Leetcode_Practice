package Problems;

public class SudokuSolver {

    public static void main(String[] args) {
        char[][] board = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}
        };

        System.out.println("=== Puzzle ===");
        print(board);

        long t0 = System.nanoTime();
        solveSudoku(board);
        long ms = (System.nanoTime() - t0) / 1_000_000;

        System.out.println("=== Solved (" + ms + " ms) ===");
        print(board);
        System.out.println("Valid solution? " + verify(board));

        // a deliberately hard puzzle (many empty cells)
        char[][] hard = {
                {'.','.','9','7','4','8','.','.','.'},
                {'7','.','.','.','.','.','.','.','.'},
                {'.','2','.','1','.','9','.','.','.'},
                {'.','.','7','.','.','.','2','4','.'},
                {'.','6','4','.','1','.','5','9','.'},
                {'.','9','8','.','.','.','3','.','.'},
                {'.','.','.','8','.','3','.','2','.'},
                {'.','.','.','.','.','.','.','.','6'},
                {'.','.','.','2','7','5','9','.','.'}
        };
        t0 = System.nanoTime();
        solveSudoku(hard);
        System.out.println("\n=== Hard puzzle ("
                + (System.nanoTime() - t0) / 1_000_000 + " ms) ===");
        print(hard);
        System.out.println("Valid solution? " + verify(hard));
    }

    static void solveSudoku(char[][] board) {
        solve(board);
    }

    static boolean solve(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    for (char c = '1'; c <= '9'; c++) {
                        if (isValid(board, i, j, c)) {
                            board[i][j] = c;
                            if (solve(board)) return true;
                            board[i][j] = '.';        // backtrack
                        }
                    }
                    return false;                     // no digit fits
                }
            }
        }
        return true;                                  // board full
    }

    static boolean isValid(char[][] board, int row, int col, char c) {
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == c) return false;
            if (board[row][i] == c) return false;
            if (board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c) return false;
        }
        return true;
    }

    // ===== helpers =====
    static void print(char[][] b) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println("+-------+-------+-------+");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0) System.out.print("| ");
                System.out.print(b[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+");
    }

    /** checks every row, column and box contains 1-9 exactly once */
    static boolean verify(char[][] b) {
        for (int i = 0; i < 9; i++) {
            boolean[] row = new boolean[10], col = new boolean[10], box = new boolean[10];
            for (int j = 0; j < 9; j++) {
                int r = b[i][j] - '0';
                int c = b[j][i] - '0';
                int k = b[3 * (i / 3) + j / 3][3 * (i % 3) + j % 3] - '0';
                if (r < 1 || r > 9 || row[r]) return false; row[r] = true;
                if (c < 1 || c > 9 || col[c]) return false; col[c] = true;
                if (k < 1 || k > 9 || box[k]) return false; box[k] = true;
            }
        }
        return true;
    }
}

   //37
  //T.C: O(9^m) worst case, m = empty cells
 //S.C: O(m) recursion depth approach
//Backtracking with per-cell validity check approach