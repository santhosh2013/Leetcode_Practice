package DynamicProgramming2D;

public class UniquePaths {

    public static void main(String[] args) {
        System.out.println("uniquePaths(3, 7) = " + uniquePaths(3, 7));
        System.out.println("uniquePaths(3, 2) = " + uniquePaths(3, 2));
        System.out.println("uniquePaths(1, 1) = " + uniquePaths(1, 1));
        System.out.println("uniquePaths(3, 3) = " + uniquePaths(3, 3));
    }

//    public static int uniquePaths(int m, int n) {
//        int[] dp = new int[n];
//        for (int j = 0; j < n; j++) dp[j] = 1;
//
//        for (int i = 1; i < m; i++) {
//            for (int j = 1; j < n; j++) {
//                dp[j] = dp[j] + dp[j - 1];
//            }
//        }
//        return dp[n - 1];
//    }
   //62
  //T.C:O(m·n)
 //S.C:O(n)
//2D Grid DP with Row Compression approach

    public static int uniquePaths(int m, int n) {
        int N=n+m-2;
        int r=m-1;
        double res=1;
        for (int i = 1; i <= r; i++)
            res = res * (N-r+i)/i;
        return (int) res;
    }
}

   //62
  //T.C:O(min(m,n))
 //S.C:O(1)
//Combinatorics (Binomial Coefficient) approach