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
        if (nums == null || nums.length <= 1) return;
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;
        if (i >= 0) {
            int j = nums.length - 1;
            while (nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }
        reverse(nums, i + 1, nums.length - 1);
    }
    public static void swap(int[] nums, int i, int j) {
        int temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
    }
    public static void reverse(int[] nums, int i, int j) {
        while (i < j) swap(nums, i++, j--);
    }
}

   //31
  //T.C:O(n)
 //S.C:O(1)
//Single-Pass In-Place Algorithm (Find Pivot → Find Successor → Swap → Reverse Suffix) — a.k.a. the Narayana Pandita algorithm