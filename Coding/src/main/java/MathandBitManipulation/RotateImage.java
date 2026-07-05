package MathandBitManipulation;

import java.util.*;

public class RotateImage {

    public static void main(String[] args) {
        int[][] m1 = {{1,2,3},{4,5,6},{7,8,9}};
        rotate(m1);
        System.out.println("Test 1: " + Arrays.deepToString(m1));

        int[][] m2 = {{5,1,9,11},{2,4,8,10},{13,3,6,7},{15,14,12,16}};
        rotate(m2);
        System.out.println("Test 2: " + Arrays.deepToString(m2));

        int[][] m3 = {{1}};
        rotate(m3);
        System.out.println("Test 3: " + Arrays.deepToString(m3));
    }

    public static void rotate(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }
}

   //48
  //T.C:O(n²)
 //S.C:O(1)
//Transpose + Reverse Rows approach