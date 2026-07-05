package DynamicProgramming1D;

public class HouseRobberII {

    public static void main(String[] args) {
        System.out.println("Test 1: " + rob(new int[]{2,3,2}));
        System.out.println("Test 2: " + rob(new int[]{1,2,3,1}));
        System.out.println("Test 3: " + rob(new int[]{1,2,3}));
        System.out.println("Test 4: " + rob(new int[]{5}));
    }

    public static int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        return Math.max(
                robLinear(nums, 0, n - 2),
                robLinear(nums, 1, n - 1)
        );
    }

    private static int robLinear(int[] nums, int start, int end) {
        int twoBefore = 0;
        int oneBefore = 0;

        for (int i = start; i <= end; i++) {
            int current = Math.max(oneBefore, twoBefore + nums[i]);
            twoBefore = oneBefore;
            oneBefore = current;
        }

        return oneBefore;
    }
}

   //213
  //T.C:O(n)
 //S.C:O(1)
//Two Linear Passes (Reduce Circle to Line) approach