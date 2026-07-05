package BackTracking;

import java.util.*;

public class CombinationSum {

    public static void main(String[] args) {
        int[] candidates1 = {2, 3, 6, 7};
        System.out.println("Target 7: " + combinationSum(candidates1, 7));

        int[] candidates2 = {2, 3, 5};
        System.out.println("Target 8: " + combinationSum(candidates2, 8));

        int[] candidates3 = {2};
        System.out.println("Target 1: " + combinationSum(candidates3, 1));
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] candidates, int remaining, int start,
                                  List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                break;
            }
            current.add(candidates[i]);
            backtrack(candidates, remaining - candidates[i], i, current, result);
            current.remove(current.size() - 1);
        }
    }
}

   //39
  //T.C:O(N^(T/M))
 //S.C:O(T/M)
//Backtracking with Reuse + Pruning approach