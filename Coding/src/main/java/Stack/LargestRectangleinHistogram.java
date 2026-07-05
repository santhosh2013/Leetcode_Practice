package Stack;

import java.util.*;

public class LargestRectangleinHistogram {

    public static void main(String[] args) {
        int[] heights = {2, 1, 5, 6, 2, 3};

        int result = largestRectangleArea(heights);

        System.out.println(result);
    }

    public static int largestRectangleArea(int[] heights) {
        Deque<int[]> stack = new ArrayDeque<>();
        int maxArea = 0;

        for (int i = 0; i < heights.length; i++) {
            int start = i;

            while (!stack.isEmpty() && stack.peek()[1] > heights[i]) {
                int[] top = stack.pop();
                maxArea = Math.max(maxArea, top[1] * (i - top[0]));
                start = top[0];
            }

            stack.push(new int[]{start, heights[i]});
        }

        int n = heights.length;
        for (int[] bar : stack) {
            maxArea = Math.max(maxArea, bar[1] * (n - bar[0]));
        }

        return maxArea;
    }
}

   //84
  //T.C:O(n)
 //S.C:O(n)
//Monotonic Increasing Stack approach