package ArrayProblems;

import java.util.*;

public class FourSum {

    public static void main(String[] args) {
        System.out.println("Test 1: " + fourSum(new int[]{1,2,1,0,1}, 5));
        System.out.println("Test 2: " + fourSum(new int[]{2,2,2,2,1,3}, 8));
        System.out.println("Test 3: " + fourSum(new int[]{1,1,1,0}, 4));
        System.out.println("Test 4: " + fourSum(new int[]{1,0,-1,0,-2,2}, 0));
    }

    public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null || nums.length == 0)
            return res;
        int n = nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long target_2 = (long) target - nums[j] - nums[i];
                int front = j + 1;
                int back = n - 1;
                while (front < back) {
                    long two_sum = (long) nums[front] + nums[back];
                    if (two_sum < target_2) front++;
                    else if (two_sum > target_2) back--;
                    else {
                        res.add(Arrays.asList(nums[i], nums[j], nums[front], nums[back]));

                        while (front < back && nums[front] == nums[front + 1]) ++front;
                        while (front < back && nums[back] == nums[back - 1]) --back;

                        ++front;
                        --back;
                    }
                }
                while (j + 1 < n && nums[j + 1] == nums[j]) ++j;
            }
            while (i + 1 < n && nums[i + 1] == nums[i]) ++i;
        }
        return res;
    }
}
    //18
   //T.C:O(N³)
  //S.C:O(log n) auxiliary(excluding result)
 //Sorting + Two Pointers (Reduced K-Sum) approach[optimal]
//Brute Force(Sort, 3 pointers, Binary search)