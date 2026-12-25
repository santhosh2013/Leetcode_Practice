package ArrayProblems;

import java.util.*;

public class LargestSubarraywithZeroSum {
    public static void main(String[] args) {
        System.out.println("Test 1: " + maxLen(new int[]{15, -2, 2, -8, 1, 7, 10, 23}, 8));
        System.out.println("Test 2: " + maxLen(new int[]{1, 2, 3}, 3));
        System.out.println("Test 3: " + maxLen(new int[]{1, 0, -1, 2, -2}, 5));
    }

    static int maxLen(int A[], int n) {
        HashMap<Integer, Integer> m = new HashMap<>();
        int maxi = 0, sum = 0;

        for (int i = 0; i < n; i++) {
            sum += A[i];
            if (sum == 0) {
                maxi = i + 1;
            } else if (m.get(sum) != null) {
                maxi = Math.max(maxi, i - m.get(sum));
            } else {
                m.put(sum, i);
            }
        }
        return maxi;
    }
}

  //T.C:O(n)
 //S.C:O(n)
//Prefix Sum + HashMap (first occurrence) approach