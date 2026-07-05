package ArrayProblems;

import java.util.*;

public class SingleNumber {

    public static void main(String[] args) {
        System.out.println("Test 1: " + singleNumber(new int[]{2, 2, 1}));

        System.out.println("Test 2: " + singleNumber(new int[]{4, 1, 2, 1, 2}));

        System.out.println("Test 3: " + singleNumber(new int[]{1}));

        System.out.println("Test 4: " + singleNumber(new int[]{7, 3, 5, 3, 7}));

        System.out.println("Test 5: " + singleNumber(new int[]{-1, -1, -2}));
    }

    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }
}

   //136
  //T.C:O(n)
 //S.C:O(1)
//XOR (Bit Manipulation) approach