package ArrayProblems;

import java.util.*;

public class SortColors {

    public static void main(String[] args) {
        int[] a1 = {2, 0, 2, 1, 1, 0};
        sortColors(a1);
        System.out.println("Test 1: " + Arrays.toString(a1));

        int[] a2 = {2, 0, 1};
        sortColors(a2);
        System.out.println("Test 2: " + Arrays.toString(a2));

        int[] a3 = {0, 0, 0};
        sortColors(a3);
        System.out.println("Test 3: " + Arrays.toString(a3));

        int[] a4 = {2, 2, 1, 1, 0, 0};
        sortColors(a4);
        System.out.println("Test 4: " + Arrays.toString(a4));

        int[] a5 = {1};
        sortColors(a5);
        System.out.println("Test 5: " + Arrays.toString(a5));
    }

    public static void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

   //75
  //T.C:O(n)
 //S.C:O(1)
//Dutch National Flag approach