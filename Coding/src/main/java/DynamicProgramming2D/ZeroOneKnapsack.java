package DynamicProgramming2D;

public class ZeroOneKnapsack {

    public static void main(String[] args) {
        int[] w1 = {1,3,4,5}, v1 = {1,4,5,7};
        System.out.println("Test 1: " + knapsack(w1, v1, 7));

        int[] w2 = {2,3,4}, v2 = {4,5,6};
        System.out.println("Test 2: " + knapsack(w2, v2, 5));

        int[] w3 = {1,2,3}, v3 = {6,10,12};
        System.out.println("Test 3: " + knapsack(w3, v3, 5));
    }

    public static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                            dp[i][w],
                            dp[i - 1][w - weights[i - 1]] + values[i - 1]
                    );
                }
            }
        }

        return dp[n][capacity];
    }
}

   //0/1 Knapsack
  //T.C:O(n·W)
 //S.C:O(n·W) [optimizable to O(W)]
//2D Grid DP (Include/Exclude) approach