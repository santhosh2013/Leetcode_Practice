package Problems;

import java.util.*;

public class Permutations1 {

    public static void main(String[] args) {
        System.out.println("Test 1 [1,2,3]  : " + permute(new int[]{1,2,3}));
        System.out.println("Test 2 [0,1]    : " + permute(new int[]{0,1}));
        System.out.println("Test 3 [1]      : " + permute(new int[]{1}));
        System.out.println("Test 4 [-1,0,1] : " + permute(new int[]{-1,0,1}));
        System.out.println("Test 5 [1,2,3,4] count : " + permute(new int[]{1,2,3,4}).size());

        // prove the input array is left untouched
        int[] arr = {1,2,3};
        permute(arr);
        System.out.println("\nInput after permute: " + Arrays.toString(arr));  // [1, 2, 3]
    }

    static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        recurPermute(0, nums, ans);
        return ans;
    }

    static void recurPermute(int index, int[] nums, List<List<Integer>> ans) {
        if (index == nums.length) {                 // base case: array is a full permutation
            List<Integer> ds = new ArrayList<>();
            for (int i = 0; i < nums.length; i++) ds.add(nums[i]);
            ans.add(ds);
            return;
        }

        for (int i = index; i < nums.length; i++) { // i starts AT index
            swap(i, index, nums);
            recurPermute(index + 1, nums, ans);
            swap(i, index, nums);                   // backtrack
        }
    }

    static void swap(int i, int j, int[] nums) {
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }
}

   //46
  //T.C:O(n! × n)
 //S.C:O(n) recursion stack — no extra structures
//Backtracking by in-place swapping approach