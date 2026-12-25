package Problems;

import java.util.*;

public class Searcha2DMatrix {

    public static void main(String[] args) {
        int[][] matrix = {
                {1,  3,  5,  7},
                {10, 11, 16, 20},
                {23, 30, 34, 60}
        };

        System.out.println("Matrix:");
        for (int[] row : matrix) System.out.println("  " + Arrays.toString(row));
        System.out.println();

        System.out.println("Test 1 (target 3):  " + searchMatrix(matrix, 3));
        System.out.println("Test 2 (target 16): " + searchMatrix(matrix, 16));
        System.out.println("Test 3 (target 13): " + searchMatrix(matrix, 13));
        System.out.println("Test 4 (target 60): " + searchMatrix(matrix, 60));
        System.out.println("Test 5 (target 0):  " + searchMatrix(matrix, 0));
        System.out.println("Test 6 (1x1 [[5]], target 5): "
                + searchMatrix(new int[][]{{5}}, 5));
        System.out.println("Test 7 (single col, target 7): "
                + searchMatrix(new int[][]{{1},{4},{7}}, 7));

    }

    static boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int low = 0, high = m * n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int val = matrix[mid / n][mid % n];

            if (val == target)     return true;
            else if (val < target) low  = mid + 1;
            else                   high = mid - 1;
        }
        return false;
    }
}

   //74
  //T.C:O(log(m.n))
 //S.C:O(1)
//Flattened binary search approach