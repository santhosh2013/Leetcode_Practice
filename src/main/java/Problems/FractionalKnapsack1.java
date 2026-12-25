package Problems;

import java.util.Arrays;

public class FractionalKnapsack1 {

    static class Solution {
        public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
            int n = val.length;
            Integer[] idx = new Integer[n];
            for (int i = 0; i < n; i++) idx[i] = i;

            Arrays.sort(idx, (a, b) ->
                    Double.compare((double) val[b] / wt[b], (double) val[a] / wt[a]));

            double total = 0.0;
            int cap = capacity;
            for (int i = 0; i < n && cap > 0; i++) {
                int j = idx[i];
                if (wt[j] <= cap) { total += val[j]; cap -= wt[j]; }
                else { total += (double) val[j] / wt[j] * cap; cap = 0; }
            }
            return total;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][][] tests = {
                {{60, 100, 120}, {10, 20, 30}, {50}},   // 240.00
                {{60, 100},      {10, 20},     {50}},   // 160.00 (all fits)
                {{100},          {20},         {10}},   // 50.00  (partial)
                {{120, 60, 100}, {30, 10, 20}, {50}},   // 240.00 (shuffled)
                {{10, 20, 40},   {5, 10, 20},  {15}},   // 30.00  (equal ratios)
                {{60},           {10},         {0}},    // 0.00   (zero capacity)
                {{1, 1, 1},      {1, 1, 1},    {10}}    // 3.00   (cap > total wt)
        };

        for (int[][] t : tests) {
            int[] val = t[0], wt = t[1];
            int cap = t[2][0];
            double ans = sol.fractionalKnapsack(val, wt, cap);
            System.out.printf("val=%-16s wt=%-16s cap=%-3d -> %.2f   (inputs intact: %s / %s)%n",
                    Arrays.toString(val), Arrays.toString(wt), cap, ans,
                    Arrays.toString(val), Arrays.toString(wt));
        }
    }
}

  //T.C:O(n log n)
 //S.C:O(n) for the index array
//Greedy by Value/Weight Ratio (index sort) approach