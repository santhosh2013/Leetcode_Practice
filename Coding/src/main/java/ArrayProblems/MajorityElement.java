package ArrayProblems;

import java.util.*;

public class MajorityElement {

    public static void main(String[] args) {
        System.out.println("Test 1: " + majorityElement(new int[]{3, 2, 3}));

        System.out.println("Test 2: " + majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}));

        System.out.println("Test 3: " + majorityElement(new int[]{1}));

        System.out.println("Test 4: " + majorityElement(new int[]{6, 6, 6, 7, 7}));

        System.out.println("Test 5: " + majorityElement(new int[]{-1, -1, -1, 2, 3}));
    }

    public static int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}

   //169
  //T.C:O(n)
 //S.C:O(1)
//Boyer-Moore Voting approach