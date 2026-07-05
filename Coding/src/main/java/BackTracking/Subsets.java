package BackTracking;

import java.util.*;

public class Subsets {

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = subsets(nums);

        System.out.println("Subsets of [1,2,3]:");
        for (List<Integer> subset : result) {
            System.out.println(subset);
        }
        System.out.println("Total: " + result.size() + " subsets");
    }

    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}

   //78
  //T.C:O(2ⁿ × n)
 //S.C:O(n)
//Backtracking (Include/Exclude) approach