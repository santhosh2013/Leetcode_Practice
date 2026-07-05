package ArrayProblems;

import java.util.*;

public class RotateArray {

    public static void main(String[] args) {
        int[] a1 = {1,2,3,4,5,6,7};
        rotate(a1, 3);
        System.out.println("Test 1: " + Arrays.toString(a1));

        int[] a2 = {-1,-100,3,99};
        rotate(a2, 2);
        System.out.println("Test 2: " + Arrays.toString(a2));

        int[] a3 = {1,2};
        rotate(a3, 3);
        System.out.println("Test 3: " + Arrays.toString(a3));

        int[] a4 = {1};
        rotate(a4, 0);
        System.out.println("Test 4: " + Arrays.toString(a4));
    }

    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}

   //189
  //T.C:O(n)
 //S.C:O(1)
//Reversal Algorithm approach