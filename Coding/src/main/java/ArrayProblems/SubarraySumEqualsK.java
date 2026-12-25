package ArrayProblems;

import java.util.*;

public class SubarraySumEqualsK {

    public static int subarraySum(int[] nums, int k) {
        Map<Long, Integer> prefixIndex = new HashMap<>();
        long sum = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            if (sum == k) {
                maxLen = i + 1;
            }
            if (prefixIndex.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - prefixIndex.get(sum - k));
            }
            if (!prefixIndex.containsKey(sum)) {
                prefixIndex.put(sum, i);
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println("Test 1: " + subarraySum(new int[]{1, 2, 3, 1, 1, 1, 1}, 3));

        System.out.println("Test 2: " + subarraySum(new int[]{-1, 1, 1}, 1));

        System.out.println("Test 3: " + subarraySum(new int[]{2, 3, 5}, 5));

        System.out.println("Test 4: " + subarraySum(new int[]{1, 2, 3}, 100));

        System.out.println("Test 5: " + subarraySum(new int[]{0, 0, 1}, 0));

        System.out.println("Test 6: " + subarraySum(new int[]{10, 5, 2, 7, 1, 9}, 15));
    }
}

   //560
  //T.C:O(n)
 //S.C:O(n)
//Prefix Sum + HashMap approach