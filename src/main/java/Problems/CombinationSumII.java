package Problems;

import java.util.*;

public class CombinationSumII {

    public static void main(String[] args) {
        System.out.println("Test 1 [10,1,2,7,6,1,5] t=8 : "
                + combinationSum2(new int[]{10,1,2,7,6,1,5}, 8));
        System.out.println("Test 2 [2,5,2,1,2]     t=5 : "
                + combinationSum2(new int[]{2,5,2,1,2}, 5));
        System.out.println("Test 3 [1,1]           t=2 : "
                + combinationSum2(new int[]{1,1}, 2));
        System.out.println("Test 4 [2]             t=1 : "
                + combinationSum2(new int[]{2}, 1));
        System.out.println("Test 5 [1,1,1,1]       t=2 : "
                + combinationSum2(new int[]{1,1,1,1}, 2));
        System.out.println("Test 6 [3,1,3,5,1,1]   t=8 : "
                + combinationSum2(new int[]{3,1,3,5,1,1}, 8));
        System.out.println("Test 7 [1]             t=1 : "
                + combinationSum2(new int[]{1}, 1));
    }

    static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);                      // MANDATORY
        findCombinations(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    static void findCombinations(int ind, int[] arr, int target,
                                 List<List<Integer>> ans, List<Integer> ds) {
        if (target == 0) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        for (int i = ind; i < arr.length; i++) {
            if (i > ind && arr[i] == arr[i-1]) continue;  // skip sideways dups
            if (arr[i] > target) break;                   // sorted → prune rest

            ds.add(arr[i]);
            findCombinations(i + 1, arr, target - arr[i], ans, ds);
            ds.remove(ds.size() - 1);                     // undo
        }
    }
}

   //40
  //T.C:O(2^n × k)
 //S.C:O(n)
//Backtracking: sort + skip duplicates + 'i+1' approach