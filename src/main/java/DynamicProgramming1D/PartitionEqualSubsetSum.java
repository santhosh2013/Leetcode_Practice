package DynamicProgramming1D;

public class PartitionEqualSubsetSum {

    public static void main(String[] args) {
        System.out.println("Test 1: " + canPartition(new int[]{1,5,11,5}));
        System.out.println("Test 2: " + canPartition(new int[]{1,2,3,5}));
        System.out.println("Test 3: " + canPartition(new int[]{1,2,5}));
        System.out.println("Test 4: " + canPartition(new int[]{2,2,2,2}));
    }

    public static boolean canPartition(int[] nums) {
        int total = 0;
        for (int num : nums) total += num;

        if (total % 2 != 0) return false;

        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            for (int s = target; s >= num; s--) {
                dp[s] = dp[s] || dp[s - num];
            }
        }

        return dp[target];
    }
}

   //416
  //T.C:O(n·sum)
 //S.C:O(sum)
//0/1 Knapsack with 1D DP approach