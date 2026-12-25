package ArrayProblems;

import java.util.*;

public class SetMatrixZeroes {

    public static void main(String[] args) {
        int[][] m1 = {{1,1,1},{1,0,1},{1,1,1}};
        setZeroes(m1);
        System.out.println("Test 1: " + Arrays.deepToString(m1));

        int[][] m2 = {{0,1,2,0},{3,4,5,2},{1,3,1,5}};
        setZeroes(m2);
        System.out.println("Test 2: " + Arrays.deepToString(m2));

        int[][] m3 = {{1,2,3}};
        setZeroes(m3);
        System.out.println("Test 3: " + Arrays.deepToString(m3));

        int[][] m4 = {{5}};
        setZeroes(m4);
        System.out.println("Test 4: " + Arrays.deepToString(m4));
    }

    public static void setZeroes(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean firstColHasZero = false;

        for (int i = 0; i < rows; i++) {
            if (matrix[i][0] == 0) firstColHasZero = true;
            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (matrix[0][0] == 0) {
            for (int j = 0; j < cols; j++) matrix[0][j] = 0;
        }
        if (firstColHasZero) {
            for (int i = 0; i < rows; i++) matrix[i][0] = 0;
        }
    }
}

   //73
  //T.C:O(m·n)
 //S.C:O(1)
//First Row/Column as Markers approach