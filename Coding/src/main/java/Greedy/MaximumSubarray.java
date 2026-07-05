package Greedy;

public class MaximumSubarray {

    public static void main(String[] args) {
        System.out.println("Test 1: " +
                maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
        System.out.println("Test 2: " +
                maxSubArray(new int[]{1}));
        System.out.println("Test 3: " +
                maxSubArray(new int[]{5,4,-1,7,8}));
        System.out.println("Test 4: " +
                maxSubArray(new int[]{-3,-1,-2}));
    }

    public static int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}

   //53
  //T.C:O(n)
 //S.C:O(1)
//Kadane's Algorithm approach