package ArrayProblems;

import java.util.*;

public class MoveZeroes {

    public static void main(String[] args) {
        int[] a1 = {0,1,0,3,12};
        moveZeroes(a1);
        System.out.println("Test 1: " + Arrays.toString(a1));

        int[] a2 = {0};
        moveZeroes(a2);
        System.out.println("Test 2: " + Arrays.toString(a2));

        int[] a3 = {1, 2, 3};
        moveZeroes(a3);
        System.out.println("Test 3: " + Arrays.toString(a3));

        int[] a4 = {0, 0, 1};
        moveZeroes(a4);
        System.out.println("Test 4: " + Arrays.toString(a4));

        int[] a5 = {1, 0, 2, 0, 3, 0};
        moveZeroes(a5);
        System.out.println("Test 5: " + Arrays.toString(a5));
    }

    public static void moveZeroes(int[] nums) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        while (slow < nums.length) {
            nums[slow] = 0;
            slow++;
        }
    }
}

   //283
  //T.C:O(n)
 //S.C:O(1)
//Two Pointers (slow/fast) approach