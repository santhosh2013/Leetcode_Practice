package Problems;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LargestRectangleinHistogram {

    static class Solution {
        // two-pass: leftSmall + rightSmall
        public int twoPass(int[] heights) {
            int n = heights.length;
            int[] leftSmall = new int[n], rightSmall = new int[n];
            Deque<Integer> st = new ArrayDeque<>();

            for (int i = 0; i < n; i++) {
                while (!st.isEmpty() && heights[st.peek()] >= heights[i]) st.pop();
                leftSmall[i] = st.isEmpty() ? 0 : st.peek() + 1;
                st.push(i);
            }
            st.clear();
            for (int i = n - 1; i >= 0; i--) {
                while (!st.isEmpty() && heights[st.peek()] >= heights[i]) st.pop();
                rightSmall[i] = st.isEmpty() ? n - 1 : st.peek() - 1;
                st.push(i);
            }
            int maxA = 0;
            for (int i = 0; i < n; i++)
                maxA = Math.max(maxA, heights[i] * (rightSmall[i] - leftSmall[i] + 1));
            return maxA;
        }

        // single-pass: compute area at pop time(cleanest optimal)
        public int onePass(int[] heights) {
            int n = heights.length, maxA = 0;
            Deque<Integer> st = new ArrayDeque<>();
            for (int i = 0; i <= n; i++) {
                int cur = (i == n) ? 0 : heights[i];          // sentinel flush ✅
                while (!st.isEmpty() && heights[st.peek()] >= cur) {
                    int height = heights[st.pop()];
                    int width = st.isEmpty() ? i : i - st.peek() - 1;
                    maxA = Math.max(maxA, height * width);
                }
                st.push(i);
            }
            return maxA;
        }
    }

    // O(n^2) oracle
    static int brute(int[] h) {
        int n = h.length, best = 0;
        for (int i = 0; i < n; i++) {
            int minH = h[i];
            for (int j = i; j < n; j++) {
                minH = Math.min(minH, h[j]);
                best = Math.max(best, minH * (j - i + 1));
            }
        }
        return best;
    }

    static void run(String label, int[] h) {
        Solution s = new Solution();
        int a = s.twoPass(h.clone()), b = s.onePass(h.clone()), exp = brute(h);
        System.out.printf("%-22s %-24s -> %-5d (expected %-5d) %s%n",
                label, Arrays.toString(h), a, exp,
                (a == exp && b == exp) ? "✓" : "✗ MISMATCH");
    }

    public static void main(String[] args) {
        run("LC 84 sample",     new int[]{2, 1, 5, 6, 2, 3});
        run("LC 84 sample 2",   new int[]{2, 4});
        run("all equal",        new int[]{2, 2, 2, 2});
        run("single bar",       new int[]{5});
        run("strictly asc",     new int[]{1, 2, 3, 4, 5});
        run("strictly desc",    new int[]{5, 4, 3, 2, 1});
        run("valley",           new int[]{6, 2, 5, 4, 5, 1, 6});
        run("with zeros",       new int[]{0, 9, 0});
        run("plateau in middle",new int[]{1, 3, 3, 3, 1});
        run("two peaks",        new int[]{4, 1, 4});
    }
}

   //84
  //T.C:O(n)
 //S.C:O(n)
//Previous Smaller + Next Smaller via Monotonic Stack (Two-Pass) approach