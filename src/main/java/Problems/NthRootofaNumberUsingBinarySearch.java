package Problems;

public class NthRootofaNumberUsingBinarySearch {

    static class Solution {
        public int nthRoot(int n, int m) {
            int low = 1, high = m;
            while (low <= high) {
                int mid = low + (high - low) / 2;
                long val = power(mid, n, m);
                if (val == m) return mid;
                else if (val < m) low = mid + 1;
                else high = mid - 1;
            }
            return -1;
        }

        private long power(int base, int n, int m) {
            long ans = 1;
            for (int i = 0; i < n; i++) {
                ans *= base;
                if (ans > m) return m + 1;
            }
            return ans;
        }
    }

    // real-valued version (your original algorithm, ported)
    static double getNthRoot(int n, int m) {
        double low = 0, high = m, eps = 1e-7;
        if (m < 1) high = 1;                       // handles m in (0,1)
        while ((high - low) > eps) {
            double mid = (low + high) / 2.0;
            double p = 1.0;
            for (int i = 0; i < n; i++) p *= mid;
            if (p < m) low = mid; else high = mid;
        }
        return low;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] tests = {
                {2, 9},          //  3
                {3, 9},          // -1  (9 is not a perfect cube)
                {3, 27},         //  3
                {4, 69},         // -1
                {1, 7},          //  7  (1st root)
                {2, 1},          //  1
                {30, 1},         //  1  (overflow stress: mid^30)
                {5, 1024},       //  4  (4^5 = 1024)
                {2, 1000000000}, // -1  (not a perfect square)
                {2, 999950884}   //  31622  (31622^2)
        };

        System.out.println("--- integer nth root ---");
        for (int[] t : tests)
            System.out.printf("n=%-3d m=%-11d -> %d%n", t[0], t[1], sol.nthRoot(t[0], t[1]));

        System.out.println("\n--- real-valued (binary search vs Math.pow) ---");
        int[][] reals = { {3, 27}, {4, 69}, {2, 2}, {5, 100} };
        for (int[] t : reals)
            System.out.printf("n=%d m=%-4d -> bs=%.6f  pow=%.6f%n",
                    t[0], t[1], getNthRoot(t[0], t[1]), Math.pow(t[1], 1.0 / t[0]));
    }
}

  //T.C:O(n log m)
 //S.C:O(1)
//Binary Search on Real Answer Space (Bisection on Monotonic Function) approach