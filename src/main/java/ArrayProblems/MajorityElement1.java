package ArrayProblems;

import java.util.*;

public class MajorityElement1 {

    public static int findMajorityElement(int[] arr) {
        int candidate = 0, count = 0;

        // Phase 1: Boyer-Moore voting
        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        // Phase 2: verify
        int freq = 0;
        for (int num : arr) {
            if (num == candidate) freq++;
        }
            return (freq > arr.length / 2) ? candidate : -1;
    }

    public static void main(String[] args) {
        System.out.println("Test 1: " + findMajorityElement(new int[]{2, 3, 9, 2, 2}));
        System.out.println("Test 2: " + findMajorityElement(new int[]{8, 5, 1, 9}));
        System.out.println("Test 3: " + findMajorityElement(new int[]{8, 8, 8, 8, 8, 9, 1}));
        System.out.println("Test 4: " + findMajorityElement(new int[]{2, 2, 3, 3}));
        System.out.println("Test 5: " + findMajorityElement(new int[]{1}));
        System.out.println("Test 6: " + findMajorityElement(new int[]{-5, -5, -5, 2}));
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Boyer-Moore Voting + Verification approach