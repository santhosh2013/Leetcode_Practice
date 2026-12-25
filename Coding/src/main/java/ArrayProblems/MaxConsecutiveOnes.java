package ArrayProblems;

import java.util.*;

public class MaxConsecutiveOnes {

    public static void main(String[] args) {
        System.out.println("Test 1: " + findMaxConsecutiveOnes(new int[]{1, 1, 0, 1, 1, 1}));

        System.out.println("Test 2: " + findMaxConsecutiveOnes(new int[]{1, 0, 1, 1, 0, 1}));

        System.out.println("Test 3: " + findMaxConsecutiveOnes(new int[]{0, 0, 0}));

        System.out.println("Test 4: " + findMaxConsecutiveOnes(new int[]{1, 1, 1, 1}));

        System.out.println("Test 5: " + findMaxConsecutiveOnes(new int[]{0, 1, 1, 1, 0}));

        System.out.println("Test 6: " + findMaxConsecutiveOnes(new int[]{1}));
    }

    public static int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
        int currentCount = 0;

        for (int num : nums) {
            if (num == 1) {
                currentCount++;
                maxCount = Math.max(maxCount, currentCount);
            } else {
                currentCount = 0;
            }
        }
        return maxCount;
    }
}

   //485
  //T.C:O(n)
 //S.C:O(1)
//Running Counter approach