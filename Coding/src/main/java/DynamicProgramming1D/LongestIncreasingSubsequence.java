package DynamicProgramming1D;

import java.util.*;

public class LongestIncreasingSubsequence {

    public static void main(String[] args) {
        System.out.println("Test 1: " +
                lengthOfLIS(new int[]{10,9,2,5,3,7,101,18}));
        System.out.println("Test 2: " +
                lengthOfLIS(new int[]{0,1,0,3,2,3}));
        System.out.println("Test 3: " +
                lengthOfLIS(new int[]{7,7,7,7,7}));
    }

    public static int lengthOfLIS(int[] nums) {
        List<Integer> tails = new ArrayList<>();

        for (int num : nums) {
            int left = 0, right = tails.size();
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails.get(mid) < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            if (left == tails.size()) {
                tails.add(num);
            } else {
                tails.set(left, num);
            }
        }

        return tails.size();
    }
}

   //300
  //T.C:O(n log n)
 //S.C:O(n)
//Binary Search (Patience Sorting) approach