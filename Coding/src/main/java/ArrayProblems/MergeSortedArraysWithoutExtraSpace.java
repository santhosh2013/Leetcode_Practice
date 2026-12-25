package ArrayProblems;

import java.util.*;

public class MergeSortedArraysWithoutExtraSpace {

    public static void main(String[] args) {
        long[] a1 = {1, 4, 7, 8, 10}, b1 = {2, 3, 9};
        mergeTwoSortedArraysWithoutExtraSpace(a1, b1);
        System.out.println("Test 1: a=" + Arrays.toString(a1) + " b=" + Arrays.toString(b1));

        long[] a2 = {1, 3, 5, 7}, b2 = {0, 2, 6, 8, 9};
        mergeTwoSortedArraysWithoutExtraSpace(a2, b2);
        System.out.println("Test 2: a=" + Arrays.toString(a2) + " b=" + Arrays.toString(b2));

        long[] a3 = {2, 2, 3}, b3 = {1, 1, 4};
        mergeTwoSortedArraysWithoutExtraSpace(a3, b3);
        System.out.println("Test 3: a=" + Arrays.toString(a3) + " b=" + Arrays.toString(b3));
    }

    public static void mergeTwoSortedArraysWithoutExtraSpace(long[] a, long[] b) {
        int n = a.length, m = b.length, total = n + m;
        int gap = (total + 1) / 2;

        while (gap > 0) {
            int left = 0, right = left + gap;
            while (right < total) {
                if (left < n && right < n) {
                    if (a[left] > a[right]) swap(a, left, a, right);
                } else if (left < n && right >= n) {
                    if (a[left] > b[right - n]) swap(a, left, b, right - n);
                } else {
                    if (b[left - n] > b[right - n]) swap(b, left - n, b, right - n);
                }
                left++;
                right++;
            }
            if (gap == 1) break;
            gap = (gap + 1) / 2;
        }
    }

    private static void swap(long[] arr1, int i, long[] arr2, int j) {
        long temp = arr1[i];
        arr1[i] = arr2[j];
        arr2[j] = temp;
    }
}

  //T.C:O((N+M)log(N+M))
 //S.C:O(1)
//Gap Method (Shell Sort) approach