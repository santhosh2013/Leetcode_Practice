package ArrayProblems;

import java.util.*;

public class MergeSortedArray {

    public static void main(String[] args) {
        int[] n1a = {1, 2, 3, 0, 0, 0};
        merge(n1a, 3, new int[]{2, 5, 6}, 3);
        System.out.println("Test 1: " + Arrays.toString(n1a));

        int[] n2a = {1};
        merge(n2a, 1, new int[]{}, 0);
        System.out.println("Test 2: " + Arrays.toString(n2a));

        int[] n3a = {0};
        merge(n3a, 0, new int[]{1}, 1);
        System.out.println("Test 3: " + Arrays.toString(n3a));

        int[] n4a = {4, 5, 6, 0, 0, 0};
        merge(n4a, 3, new int[]{1, 2, 3}, 3);
        System.out.println("Test 4: " + Arrays.toString(n4a));

        int[] n5a = {2, 0};
        merge(n5a, 1, new int[]{1}, 1);
        System.out.println("Test 5: " + Arrays.toString(n5a));
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                k--;
                i--;
            } else {
                nums1[k] = nums2[j];
                k--;
                j--;
            }
        }
    }
}

   //88
  //T.C:O(n + m)
 //S.C:O(1)
//Two Pointers — Merge from the Back (in-place) approach