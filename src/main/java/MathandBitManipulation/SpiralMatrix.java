package MathandBitManipulation;

import java.util.*;

public class SpiralMatrix {

    public static void main(String[] args) {
        int[][] m1 = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println("Test 1: " + spiralOrder(m1));

        int[][] m2 = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        System.out.println("Test 2: " + spiralOrder(m2));

        int[][] m3 = {{7}};
        System.out.println("Test 3: " + spiralOrder(m3));
    }

    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0) return result;

        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) {
                result.add(matrix[top][j]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;

            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    result.add(matrix[bottom][j]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }

        return result;
    }
}

   //54
  //T.C:O(m·n)
 //S.C:O(1)
//Four Boundary Tracking approach