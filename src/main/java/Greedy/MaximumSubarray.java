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
        int s=0;
        int m=nums[0];
        for(int i=0;i<nums.length;i++)
        {
            s+=nums[i];
            if(s>m) m=s;
            if(s<0) s=0;
        }
        return m;
    }
}

    //53
  //T.C:O(n)
 //S.C:O(1)
//Kadane's Algorithm approach