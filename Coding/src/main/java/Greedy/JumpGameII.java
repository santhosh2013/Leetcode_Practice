package Greedy;

public class JumpGameII {

    public static void main(String[] args) {
        System.out.println("Test 1: " + jump(new int[]{2,3,1,1,4}));
        System.out.println("Test 2: " + jump(new int[]{2,3,0,1,4}));
        System.out.println("Test 3: " + jump(new int[]{0}));
        System.out.println("Test 4: " + jump(new int[]{1,2,1,1,1}));
    }

    public static int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= nums.length - 1) break;
            }
        }

        return jumps;
    }
}

   //45
  //T.C:O(n)
 //S.C:O(1)
//Greedy BFS-like Level Traversal approach