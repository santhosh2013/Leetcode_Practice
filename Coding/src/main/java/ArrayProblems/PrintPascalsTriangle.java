package ArrayProblems;

import java.util.*;

public class PrintPascalsTriangle {

    public static void main(String[] args) {
        System.out.println("N = 5:");
        printTriangle(pascalTriangle(5));

        System.out.println("\nN = 3:");
        printTriangle(pascalTriangle(3));

        System.out.println("\nN = 1:");
        printTriangle(pascalTriangle(1));
    }

    public static int[][] pascalTriangle(int N) {
        int[][] triangle = new int[N][];
        for (int row = 0; row < N; row++) {
            triangle[row] = new int[row + 1];
            triangle[row][0] = 1;
            triangle[row][row] = 1;
            for (int col = 1; col < row; col++) {
                triangle[row][col] = triangle[row - 1][col - 1] + triangle[row - 1][col];
            }
        }
        return triangle;
    }


    private static void printTriangle(int[][] triangle) {
        for (int[] row : triangle) {
            StringBuilder sb = new StringBuilder();
            for (int val : row) sb.append(val).append(" ");
            System.out.println(sb.toString().trim());
        }
    }
}

  //T.C:O(n²)
 //S.C:O(n²)
//Row-by-Row Construction approach