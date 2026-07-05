package ArrayProblems;

import java.util.*;

public class MajorityElementII {

    public static void main(String[] args) {
        System.out.println("Test 1: " + majorityElement(new int[]{3,2,3}));
        System.out.println("Test 2: " + majorityElement(new int[]{1}));
        System.out.println("Test 3: " + majorityElement(new int[]{1,2}));
        System.out.println("Test 4: " + majorityElement(new int[]{2,2,1,3,1,1,3,1,1}));
        System.out.println("Test 5: " + majorityElement(new int[]{1,2,3}));
    }

    public static List<Integer> majorityElement(int[] nums) {
        int candidate1 = 0, candidate2 = 1;
        int count1 = 0, count2 = 0;

        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
            else if (count1 == 0) { candidate1 = num; count1 = 1; }
            else if (count2 == 0) { candidate2 = num; count2 = 1; }
            else { count1--; count2--; }
        }

        count1 = 0; count2 = 0;
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        List<Integer> result = new ArrayList<>();
        int n = nums.length;
        if (count1 > n / 3) result.add(candidate1);
        if (count2 > n / 3) result.add(candidate2);

        return result;
    }
}

    //229
  //T.C:O(n)
 //S.C:O(1)
//Boyer-Moore Voting (2 candidates) approach