package TwoPointers;

public class TrappingRainWater {

    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

        int result = trap(height);

        System.out.println(result);
    }

    public static int trap(int[] height) {
        if (height.length == 0) return 0;

        int left = 0;
        int right = height.length - 1;
        int leftMax = height[left];
        int rightMax = height[right];
        int water = 0;

        while (left < right) {
            if (leftMax < rightMax) {
                left++;
                if(height[left]>leftMax)
                    leftMax=height[left];
                water += leftMax - height[left];
            } else {
                right--;
                if(height[right]>rightMax)
                    rightMax=height[right];
                water += rightMax - height[right];
            }
        }

        return water;
    }
}

   //42
  //T.C:O(n)
 //S.C:O(1)
//Two Pointers + Track Left/Right Max approach