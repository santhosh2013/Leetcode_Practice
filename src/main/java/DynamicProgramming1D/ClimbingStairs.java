package DynamicProgramming1D;

public class ClimbingStairs {

    public static void main(String[] args) {
        System.out.println("climbStairs(2) = " + climbStairs(2));
        System.out.println("climbStairs(3) = " + climbStairs(3));
        System.out.println("climbStairs(5) = " + climbStairs(5));
        System.out.println("climbStairs(10) = " + climbStairs(10));
    }

    public static int climbStairs(int n) {
        if (n <= 2) return n;

        int oneStepBefore = 2;
        int twoStepsBefore = 1;
        int current = 0;

        for (int i = 3; i <= n; i++) {
            current = oneStepBefore + twoStepsBefore;
            twoStepsBefore = oneStepBefore;
            oneStepBefore = current;
        }

        return current;
    }
}

   //70
  //T.C:O(n)
 //S.C:O(1)
//Bottom-Up DP with Rolling Variables approach