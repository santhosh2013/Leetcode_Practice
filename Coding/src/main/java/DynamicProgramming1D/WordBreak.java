package DynamicProgramming1D;

import java.util.*;

public class WordBreak {

    public static void main(String[] args) {
        System.out.println("Test 1: " +
                wordBreak("leetcode", Arrays.asList("leet","code")));
        System.out.println("Test 2: " +
                wordBreak("applepenapple", Arrays.asList("apple","pen")));
        System.out.println("Test 3: " +
                wordBreak("catsandog",
                        Arrays.asList("cats","dog","sand","and","cat")));
    }

    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();

        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}

   //139
  //T.C:O(n²·L) ≈ O(n²)
 //S.C:O(n)
//Bottom-Up DP (String Segmentation) approach