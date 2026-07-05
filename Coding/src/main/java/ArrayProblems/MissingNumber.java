package ArrayProblems;

import java.util.*;

public class MissingNumber {

    public static void main(String[] args) {
        System.out.println("Test 1: " + missingNumber(new int[]{3, 0, 1}));

        System.out.println("Test 2: " + missingNumber(new int[]{0, 1}));

        System.out.println("Test 3: " + missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}));

        System.out.println("Test 4: " + missingNumber(new int[]{0}));

        System.out.println("Test 5: " + missingNumber(new int[]{1}));
    }

    public static int missingNumber(int[] nums) {
        int n=nums.length;
        int x=n;
        for(int i=0;i<n;i++)
        {
            x=x^i^nums[i];
        }
        return x;
    }
}

   //268
  //T.C:O(n)
 //S.C:O(1)
//XOR (Bit Manipulation) approach