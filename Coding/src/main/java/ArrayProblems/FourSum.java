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
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }
}

  //T.C:O(N³)
 //S.C:O(1)
//Sort + Two Loops + Two Pointers approach