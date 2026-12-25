package Problems;

import java.util.ArrayList;
import java.util.Collections;

public class SubsetSums {

    static class Solution {
        public ArrayList<Integer> subsetSums(int[] arr) {
            ArrayList<Integer> sumSubset = new ArrayList<>();
            func(0, 0, arr, arr.length, sumSubset);
            Collections.sort(sumSubset);
            return sumSubset;
        }

        private void func(int ind, int sum, int[] arr, int N, ArrayList<Integer> sumSubset) {
            if (ind == N) {
                sumSubset.add(sum);
                return;
            }
            func(ind + 1, sum + arr[ind], arr, N, sumSubset);
            func(ind + 1, sum, arr, N, sumSubset);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] tests = {
                {2, 3},              // [0, 2, 3, 5]
                {5, 2, 1},           // [0, 1, 2, 3, 5, 6, 7, 8]
                {1, 2, 1},           // [0, 1, 1, 2, 2, 3, 3, 4]  <- duplicates kept
                {3},                 // [0, 3]
                {},                  // [0]  <- empty subset only
                {0, 0},              // [0, 0, 0, 0]
                {-1, 2}              // [-1, 0, 1, 2]  <- negatives fine
        };

        for (int[] t : tests) {
            ArrayList<Integer> res = sol.subsetSums(t);
            System.out.printf("%-14s -> %-34s (size %d = 2^%d)%n",
                    java.util.Arrays.toString(t), res, res.size(), t.length);
        }
    }
}


  //T.C: O(2^n . n)
 //S.C: O(2^n) output + O(n) stack
//Recursive Pick / Not-Pick Subset Generation (Subset-Sum Enumeration) approach