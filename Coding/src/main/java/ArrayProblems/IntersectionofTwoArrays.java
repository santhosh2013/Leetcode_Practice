package ArrayProblems;

import java.util.*;

public class IntersectionofTwoArrays {

    public static void main(String[] args) {
        int[] a1 = {1, 2, 2, 1}, b1 = {2, 2};
        System.out.println("Test 1: " + Arrays.toString(intersection(a1, b1)));

        int[] a2 = {4, 9, 5}, b2 = {9, 4, 9, 8, 4};
        System.out.println("Test 2: " + Arrays.toString(intersection(a2, b2)));

        int[] a3 = {1, 2, 3}, b3 = {4, 5, 6};
        System.out.println("Test 3: " + Arrays.toString(intersection(a3, b3)));

        int[] a4 = {1, 1, 1}, b4 = {1, 1};
        System.out.println("Test 4: " + Arrays.toString(intersection(a4, b4)));

        int[] a5 = {}, b5 = {1, 2};
        System.out.println("Test 5: " + Arrays.toString(intersection(a5, b5)));
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        for (int x : nums1) {
            set.add(x);
        }
        for (int x : nums2) {
            if (set.contains(x)) {
                result.add(x);
            }
        }

        int[] arr = new int[result.size()];
        int i = 0;
        for (int x : result) {
            arr[i++] = x;
        }
        return arr;
    }
}

   //349
  //T.C:O(n + m)
 //S.C:O(n)
//HashSet approach