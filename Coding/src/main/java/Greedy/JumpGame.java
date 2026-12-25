package Greedy;

public class JumpGame {

    public static void main(String[] args) {
        System.out.println("Test 1: " + canJump(new int[]{2,3,1,1,4}));
        System.out.println("Test 2: " + canJump(new int[]{3,2,1,0,4}));
        System.out.println("Test 3: " + canJump(new int[]{0}));
        System.out.println("Test 4: " + canJump(new int[]{2,0,0}));
    }

    public static boolean canJump(int[] nums) {
        int farthest = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) return false;
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) return true;
        }

        return true;
    }
}

   //55
  //T.C:O(n)
 //S.C:O(1)
//Greedy (Farthest Reachable Index) approach