package Problems;

import java.util.Arrays;

public class MinimumPlatforms {

    static class Solution {
        public int minPlatform(int arr[], int dep[]) {
            Arrays.sort(arr);
            Arrays.sort(dep);
            int plat_needed = 1, result = 1;
            int i = 1, j = 0;
            while (i < arr.length && j < arr.length) {
                if (arr[i] <= dep[j]) {
                    plat_needed++;
                    i++;
                } else if (arr[i] > dep[j]) {
                    plat_needed--;
                    j++;
                }
                if (plat_needed > result) result = plat_needed;
            }
            return result;
        }
    }

    // O(n^2) brute force — count overlaps for verification
    static int brute(int[] arr, int[] dep) {
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            int cnt = 1;
            for (int j = 0; j < arr.length; j++)
                if (i != j && arr[j] <= arr[i] && dep[j] >= arr[i]) cnt++;
            best = Math.max(best, cnt);
        }
        return best;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][][] tests = {
                {{900, 940, 950, 1100, 1500, 1800}, {910, 1200, 1120, 1130, 1900, 2000}}, // 3
                {{900, 1100, 1235}, {1000, 1200, 1240}},                                   // 1
                {{900, 910}, {910, 1000}},                                                 // 2 (exact tie)
                {{1000, 935, 1100}, {1200, 1240, 1130}},                                   // 3
                {{200, 210, 300, 320, 350, 500}, {230, 340, 320, 430, 400, 520}},          // 2
                {{1000}, {1100}}                                                           // 1
        };

        for (int[][] t : tests) {
            int[] a = t[0].clone(), d = t[1].clone();   // solution sorts in place
            int got = sol.minPlatform(t[0], t[1]);
            int exp = brute(a.clone(), d.clone());
            System.out.printf("arr=%-40s dep=%-40s -> %d%n",
                    Arrays.toString(a), Arrays.toString(d), got);
        }
    }
}

  //T.C:O(n log n)
 //S.C:O(1) auxiliary
//Sort + Two-Pointer Merge Sweep (Greedy / Sweep-Line, a.k.a. "maximum overlapping intervals") approach