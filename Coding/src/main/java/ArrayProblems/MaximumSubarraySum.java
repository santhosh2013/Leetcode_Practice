package ArrayProblems;

import java.util.*;

public class MaximumSubarraySum {

    public static void main(String[] args) {
        System.out.println("Test 1: " + maxSubarraySum(
                new int[]{1, 2, 7, -4, 3, 2, -10, 9, 1}, 9));

        System.out.println("Test 2: " + maxSubarraySum(
                new int[]{10, 20, -30, 40, -50, 60}, 6));

        System.out.println("Test 3: " + maxSubarraySum(
                new int[]{-3, -5, -6}, 3));

        System.out.println("Test 4: " + maxSubarraySum(
                new int[]{-7,-8,-16,-4,-8,-5,-7,-11,-10,-12,-4,-6,-4,-16,-10}, 15));

        System.out.println("Test 5: " + maxSubarraySum(
                new int[]{5}, 1));
    }

    public static long maxSubarraySum(int[] arr, int n) {
        long c = 0, d = 0;

        for (int i = 0; i < n; i++) {
            d += arr[i];
            if (d < 0) {
                d = 0;
            }
            c = Math.max(c, d);
        }
        return c;
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Kadane's Algorithm approach