package ArrayProblems;

import java.util.*;

public class NextPermutation {

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3};
        nextPermutation(a1);
        System.out.println("Test 1: " + Arrays.toString(a1));

        int[] a2 = {3, 2, 1};
        nextPermutation(a2);
        System.out.println("Test 2: " + Arrays.toString(a2));

        int[] a3 = {1, 1, 5};
        nextPermutation(a3);
        System.out.println("Test 3: " + Arrays.toString(a3));

        int[] a4 = {1, 3, 2};
        nextPermutation(a4);
        System.out.println("Test 4: " + Arrays.toString(a4));

        int[] a5 = {2, 3, 1};
        nextPermutation(a5);
        System.out.println("Test 5: " + Arrays.toString(a5));
    }

    public static void nextPermutation(int[] nums) {
        int n = nums.length, pivot = -1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) { pivot = i; break; }
        }

        if (pivot != -1) {
            for (int i = n - 1; i > pivot; i--) {
                if (nums[i] > nums[pivot]) { swap(nums, i, pivot); break; }
            }
        }

        reverse(nums, pivot + 1, n - 1);
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) { swap(nums, left++, right--); }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
    }
}

   //31
  //T.C:O(n)
 //S.C:O(1)
//Pivot-Swap-Reverse (in place) approach