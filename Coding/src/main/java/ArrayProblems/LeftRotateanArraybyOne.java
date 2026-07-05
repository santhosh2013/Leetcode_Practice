package ArrayProblems;

import java.util.*;

public class LeftRotateanArraybyOne {

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4, 5};
        leftRotateByOne(a1);
        System.out.println("Test 1: " + Arrays.toString(a1));

        int[] a2 = {10, 20, 30};
        leftRotateByOne(a2);
        System.out.println("Test 2: " + Arrays.toString(a2));

        int[] a3 = {7};
        leftRotateByOne(a3);
        System.out.println("Test 3: " + Arrays.toString(a3));

        int[] a4 = {1, 2};
        leftRotateByOne(a4);
        System.out.println("Test 4: " + Arrays.toString(a4));
    }

    public static int[] leftRotateByOne(int[] nums) {
        if (nums.length <= 1)
        {
            return nums;
        }
        int first = nums[0];
        for (int i = 0; i < nums.length - 1; i++) {
            nums[i] = nums[i + 1];
        }
        nums[nums.length - 1] = first;
        return nums;
    }
}

  //T.C:O(n)
 //S.C:O(1)
//In-Place Shift approach