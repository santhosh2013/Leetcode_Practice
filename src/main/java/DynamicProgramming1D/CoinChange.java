package DynamicProgramming1D;

import java.util.*;

public class CoinChange {

    public static void main(String[] args) {
        System.out.println("Test 1: " +
                coinChange(new int[]{1,2,5}, 11));
        System.out.println("Test 2: " +
                coinChange(new int[]{2}, 3));
        System.out.println("Test 3: " +
                coinChange(new int[]{1}, 0));
        System.out.println("Test 4: " +
                coinChange(new int[]{1,2,5}, 100));
    }

    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }
}

   //322
  //T.C:O(n·amount)
 //S.C:O(amount)
//Bottom-Up DP (Unbounded Knapsack) approach