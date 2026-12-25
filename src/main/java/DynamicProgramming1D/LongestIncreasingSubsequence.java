package DynamicProgramming1D;

import java.util.*;

public class LongestIncreasingSubsequence {

    public static void main(String[] args) {
        System.out.println("Test 1: " + lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        System.out.println("Test 2: " + lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}));
        System.out.println("Test 3: " + lengthOfLIS(new int[]{7, 7, 7, 7, 7}));
        System.out.println("Test 4: " + lengthOfLIS(new int[]{2, 5, 3, 7, 11, 8, 10, 13, 6}));
        System.out.println("Test 5: " + lengthOfLIS(new int[]{1, 2, 3, 4, 5}));
        System.out.println("Test 6: " + lengthOfLIS(new int[]{5, 4, 3, 2, 1}));
        System.out.println("Test 7: " + lengthOfLIS(new int[]{}));
        System.out.println("Test 8: " + lengthOfLIS(new int[]{42}));
    }

    public static int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int len = 0;

        for (int num : nums) {
            int left = 0, right = len;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            tails[left] = num;
            if (left == len) len++;
        }

        return len;
    }
}

   //300
  //T.C:O(n log n)
 //S.C:O(n)
//Binary Search (Patience Sorting) approach