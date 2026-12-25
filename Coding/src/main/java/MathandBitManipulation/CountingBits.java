package MathandBitManipulation;

import java.util.*;

public class CountingBits {

    public static void main(String[] args) {
        System.out.println("Test 1: " + Arrays.toString(countBits(2)));
        System.out.println("Test 2: " + Arrays.toString(countBits(5)));
        System.out.println("Test 3: " + Arrays.toString(countBits(0)));
    }

    public static int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }
}

   //338
  //T.C:O(n)
 //S.C:O(n)
//Dynamic Programming (Bit Recurrence) approach