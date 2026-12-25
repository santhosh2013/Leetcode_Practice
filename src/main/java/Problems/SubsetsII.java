package Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class SubsetsII {

    static class Solution {
        public void findSubsets(int ind, int[] nums, List<Integer> ds, List<List<Integer>> ansList) {
            ansList.add(new ArrayList<>(ds));
            for (int i = ind; i < nums.length; i++) {
                if (i != ind && nums[i] == nums[i - 1]) continue;
                ds.add(nums[i]);
                findSubsets(i + 1, nums, ds, ansList);
                ds.remove(ds.size() - 1);
            }
        }

        public List<List<Integer>> subsetsWithDup(int[] nums) {
            Arrays.sort(nums);
            List<List<Integer>> ansList = new ArrayList<>();
            findSubsets(0, nums, new ArrayList<>(), ansList);
            return ansList;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] tests = {
                {1, 2, 2},        // 6 subsets
                {0},              // 2
                {1, 2, 3},        // 8 (no dups -> full power set)
                {4, 4, 4, 1, 4},  // 1 + four 4-groups -> 10
                {2, 1, 2},        // unsorted dups -> 6
                {1, 1},           // 3
                {}                // 1 ([])
        };

        for (int[] t : tests) {
            int[] copy = t.clone();               // method sorts in place
            List<List<Integer>> res = sol.subsetsWithDup(t);
            boolean allUnique = new HashSet<>(res).size() == res.size();
            System.out.printf("%-16s -> %-58s count=%-3d unique=%b%n",
                    Arrays.toString(copy), res, res.size(), allUnique);
        }
    }
}

   //90
  //T.C:O(2"n x n)
 //S.C:O(2"n x n) output, O(n) stack
//Backtracking with Sort + Skip-Duplicates-at-Same-Level ("power set with pruning") appraoch