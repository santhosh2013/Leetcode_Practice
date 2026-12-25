package Problems;

import java.util.*;

public class Permutations {

    public static void main(String[] args) {
        System.out.println("Test 1 [1,2,3] : " + permute(new int[]{1,2,3}));
        System.out.println("Test 2 [0,1]   : " + permute(new int[]{0,1}));
        System.out.println("Test 3 [1]     : " + permute(new int[]{1}));
        System.out.println("Test 4 [1,2,3,4] count : " + permute(new int[]{1,2,3,4}).size());
        System.out.println("Test 5 [-1,0,1]: " + permute(new int[]{-1,0,1}));

        // swap-based alternative, same output set
        System.out.println("\nSwap version [1,2,3] : " + permuteSwap(new int[]{1,2,3}));
    }

    static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        boolean[] freq = new boolean[nums.length];
        recurPermute(nums, ds, ans, freq);
        return ans;
    }

    static void recurPermute(int[] nums, List<Integer> ds,
                             List<List<Integer>> ans, boolean[] freq) {
        if (ds.size() == nums.length) {
            ans.add(new ArrayList<>(ds));   // snapshot, not the reference
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!freq[i]) {
                freq[i] = true;
                ds.add(nums[i]);
                recurPermute(nums, ds, ans, freq);
                ds.remove(ds.size() - 1);   // undo
                freq[i] = false;            // undo
            }
        }
    }

    // ===== O(1)-extra-space swap version =====
    static List<List<Integer>> permuteSwap(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        swapPermute(0, nums, ans);
        return ans;
    }

    static void swapPermute(int index, int[] nums, List<List<Integer>> ans) {
        if (index == nums.length) {
            List<Integer> cur = new ArrayList<>();
            for (int n : nums) cur.add(n);
            ans.add(cur);
            return;
        }
        for (int i = index; i < nums.length; i++) {
            swap(nums, index, i);
            swapPermute(index + 1, nums, ans);
            swap(nums, index, i);          // undo the swap
        }
    }

    static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}

   //46
  //T.C:O(n! × n)
 //S.C:O(n) auxiliary
//Backtracking with a visited (freq) array approach