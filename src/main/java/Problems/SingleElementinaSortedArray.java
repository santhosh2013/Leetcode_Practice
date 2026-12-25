package Problems;

import java.util.Arrays;

public class SingleElementinaSortedArray {

    static class Solution {
        public int singleNonDuplicate(int[] nums) {
            int low = 0, high = nums.length - 2;
            while (low <= high) {
                int mid = (low + high) >> 1;
                if (nums[mid] == nums[mid ^ 1]) low = mid + 1;
                else high = mid - 1;
            }
            return nums[low];
        }
    }

    // O(n) reference to validate against
    static int brute(int[] nums) {
        int x = 0;
        for (int v : nums) x ^= v;
        return x;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] tests = {
                {1,1,2,3,3,4,4,8,8},   // 2  (middle)
                {3,3,7,7,10,11,11},    // 10 (middle)
                {1},                   // 1  (size 1)
                {1,1,2},               // 2  (last)
                {1,2,2},               // 1  (first)
                {1,1,2,2,3},           // 3  (last, longer)
                {0,1,1,2,2},           // 0  (first, longer)
                {1,1,2,2,3,3,4,4,5,5,6}// 6  (last of 11)
        };

        for (int[] t : tests) {
            int got = sol.singleNonDuplicate(t);
            int exp = brute(t);
            System.out.printf("%-30s -> %-3d (expected %-3d) %s%n",
                    Arrays.toString(t), got, exp, got == exp ? "✓" : "✗ MISMATCH");
        }
    }
}

   //540
  //T.C:O(log n)
 //S.C:O(1)
//Binary Search on Pair-Parity (XOR Buddy-Index Trick) approach