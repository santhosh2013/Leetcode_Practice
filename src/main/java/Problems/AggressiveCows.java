package Problems;

import java.util.Arrays;

public class AggressiveCows {

    static class Solution {
        public static int aggressiveCows(int[] stalls, int k) {
            Arrays.sort(stalls);
            int n = stalls.length;
            int low = 1, high = stalls[n - 1] - stalls[0], ans = 0;

            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (canPlace(stalls, k, mid)) { ans = mid; low = mid + 1; }
                else high = mid - 1;
            }
            return ans;
        }

        private static boolean canPlace(int[] stalls, int k, int dist) {
            int cows = 1, last = stalls[0];
            for (int i = 1; i < stalls.length; i++) {
                if (stalls[i] - last >= dist) {
                    cows++;
                    last = stalls[i];
                    if (cows >= k) return true;
                }
            }
            return false;
        }
    }

    // linear scan over every candidate distance (small inputs only)
    static int brute(int[] stalls, int k) {
        int[] a = stalls.clone();
        Arrays.sort(a);
        int best = 0;
        for (int d = 1; d <= a[a.length - 1] - a[0]; d++) {
            int cows = 1, last = a[0];
            for (int i = 1; i < a.length; i++)
                if (a[i] - last >= d) { cows++; last = a[i]; }
            if (cows >= k) best = d;
        }
        return best;
    }

    static void run(String label, int[] stalls, int k) {
        int got = Solution.aggressiveCows(stalls.clone(), k);
        int exp = brute(stalls, k);
        System.out.printf("%-26s k=%-3d -> %-6d (expected %-6d) %s%n",
                label, k, got, exp, got == exp ? "✓" : "✗ MISMATCH");
    }

    public static void main(String[] args) {
        run("GFG sample",        new int[]{1, 2, 4, 8, 9}, 3);        // 3
        run("classic",           new int[]{0, 3, 4, 7, 10, 9}, 4);    // 3
        run("unsorted input",    new int[]{10, 1, 2, 7, 5}, 3);       // 4
        run("k=2 (extremes)",    new int[]{1, 2, 4, 8, 9}, 2);        // 8 = max-min
        run("k=n (every stall)", new int[]{1, 2, 4, 8, 9}, 5);        // 1
        run("evenly spaced",     new int[]{0, 5, 10, 15, 20}, 3);     // 10
        run("two stalls",        new int[]{1, 100}, 2);               // 99
        run("tight cluster",     new int[]{1, 2, 3, 4, 5}, 3);        // 2
        run("large gaps",        new int[]{1, 1000, 2000, 3000}, 2);  // 2999
        run("k=3 of 4 wide",     new int[]{1, 1000, 2000, 3000}, 3);  // 1000
    }
}

  //T.C:O(n log n + n log D)
 //S.C:O(1)
//Binary Search on Answer Space + Greedy Placement Check approach