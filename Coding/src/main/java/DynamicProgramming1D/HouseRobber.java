package DynamicProgramming1D;

public class HouseRobber {

    public static void main(String[] args) {
        System.out.println("Test 1: " + rob(new int[]{1,2,3,1}));
        System.out.println("Test 2: " + rob(new int[]{2,7,9,3,1}));
        System.out.println("Test 3: " + rob(new int[]{2,1,1,2}));
    }

    public static int rob(int[] nums) {
        int twoBefore = 0;
        int oneBefore = 0;

        for (int num : nums) {
            int current = Math.max(oneBefore, twoBefore + num);
            twoBefore = oneBefore;
            oneBefore = current;
        }

        return oneBefore;
    }
}

   //198
  //T.C:O(n)
 //S.C:O(1)
//Bottom-Up DP with Rolling Variables approach