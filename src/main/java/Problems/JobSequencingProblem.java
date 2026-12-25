package Problems;

import java.util.*;

public class JobSequencingProblem {

    static class Solution {
        public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
            int n = deadline.length;

            Integer[] idx = new Integer[n];
            for (int i = 0; i < n; i++) idx[i] = i;
            Arrays.sort(idx, (a, b) -> profit[b] - profit[a]);

            int maxi = 0;
            for (int d : deadline) {
                if (d > maxi) maxi = d;
            }

            int[] result = new int[maxi + 1];
            for (int i = 1; i <= maxi; i++) result[i] = -1;

            int countJobs = 0, jobProfit = 0;

            for (int i = 0; i < n; i++) {
                int j = idx[i];
                for (int t = deadline[j]; t > 0; t--) {
                    if (result[t] == -1) {
                        result[t] = j;
                        countJobs++;
                        jobProfit += profit[j];
                        break;
                    }
                }
            }

            ArrayList<Integer> ans = new ArrayList<>();
            ans.add(countJobs);
            ans.add(jobProfit);
            return ans;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] deadline1 = {4, 1, 1, 1};
        int[] profit1   = {20, 10, 40, 30};
        System.out.println("Test 1: " + sol.jobSequencing(deadline1, profit1));

        int[] deadline2 = {2, 1, 2, 1, 1};
        int[] profit2   = {100, 19, 27, 25, 15};
        System.out.println("Test 2: " + sol.jobSequencing(deadline2, profit2));

        int[] deadline3 = {3, 1, 2, 2};
        int[] profit3   = {50, 10, 20, 30};
        System.out.println("Test 3: " + sol.jobSequencing(deadline3, profit3));
    }
}

  //T.C: O(n log n + n ⋅ d)
 //S.C: O(n + d)
//Greedy (Sort by Profit) + Slot Array approach