package Problems;

import java.util.*;

public class CombinationSum {

    public static void main(String[] args) {
        System.out.println("Test 1 [2,3,6,7] t=7 : " + combinationSum(new int[]{2,3,6,7}, 7));
        System.out.println("Test 2 [2,3,5]   t=8 : " + combinationSum(new int[]{2,3,5}, 8));
        System.out.println("Test 3 [2]       t=1 : " + combinationSum(new int[]{2}, 1));
        System.out.println("Test 4 [1]       t=1 : " + combinationSum(new int[]{1}, 1));
        System.out.println("Test 5 [1]       t=4 : " + combinationSum(new int[]{1}, 4));
        System.out.println("Test 6 [8,7,4,3] t=11: " + combinationSum(new int[]{8,7,4,3}, 11));
        System.out.println("Test 7 [3,5]     t=7 : " + combinationSum(new int[]{3,5}, 7));
    }

    static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        findCombinations(0, candidates, target, ans, new ArrayList<>());
        return ans;
    }

    static void findCombinations(int ind, int[] arr, int target,
                                 List<List<Integer>> ans, List<Integer> ds) {
        if (ind == arr.length) {
            if (target == 0) ans.add(new ArrayList<>(ds));
            return;
        }

        if (arr[ind] <= target) {                              // PICK
            ds.add(arr[ind]);
            findCombinations(ind, arr, target - arr[ind], ans, ds);
            ds.remove(ds.size() - 1);
        }
        findCombinations(ind + 1, arr, target, ans, ds);        // NOT PICK
    }
}

   //39
  //T.C:O(2^t × k)
 //S.C:O(t)
//Backtracking, pick / not-pick approach