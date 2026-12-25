package DynamicProgramming2D;

public class CoinChangeII {

    public static void main(String[] args) {
        System.out.println("Test 1: " + change(5, new int[]{1,2,5}));
        System.out.println("Test 2: " + change(3, new int[]{2}));
        System.out.println("Test 3: " + change(10, new int[]{10}));
        System.out.println("Test 4: " + change(0, new int[]{1,2,5}));
    }

    public static int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;

        for (int coin : coins) {
            for (int a = coin; a <= amount; a++) {
                dp[a] += dp[a - coin];
            }
        }

        return dp[amount];
    }
}

   //518
  //T.C:O(n·amount)
 //S.C:O(amount)
//1D Unbounded Knapsack (Counting Combinations) approach