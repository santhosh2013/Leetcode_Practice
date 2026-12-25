package Problems;

import java.util.*;

public class SplitArrayWithSameAverage {

    public static void main(String[] args) {
        System.out.println("Test 1: " + splitArraySameAverage(new int[]{1,2,3,4,5,6,7,8}));
        System.out.println("Test 2: " + splitArraySameAverage(new int[]{3,1}));
        System.out.println("Test 3: " + splitArraySameAverage(new int[]{6,8,18,3,1}));
        System.out.println("Test 4: " + splitArraySameAverage(new int[]{2,2,2,2}));
    }

    public static boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        if (n < 2) return false;

        int total = 0;
        for (int x : nums) total += x;
        int half = n / 2;

        boolean possible = false;
        for (int k = 1; k <= half; k++) {
            if ((total * k) % n == 0) { possible = true; break; }
        }
        if (!possible) return false;

        List<Set<Integer>> dp = new ArrayList<>();
        for (int k = 0; k <= half; k++) dp.add(new HashSet<>());
        dp.get(0).add(0);

        for (int num : nums) {
            for (int k = half; k >= 1; k--) {
                for (int s : dp.get(k - 1)) dp.get(k).add(s + num);
            }
        }

        for (int k = 1; k <= half; k++) {
            if ((total * k) % n == 0 && dp.get(k).contains(total * k / n)) return true;
        }
        return false;
    }
}

   //805
  //T.C:O(n²·S)
 //S.C:O(n·S)
//DP over (count, sum) approach