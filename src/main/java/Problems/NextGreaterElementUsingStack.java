package Problems;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElementUsingStack {

    static class Solution {
        // right-to-left, values on stack
        public static long[] nextLargerElement(long[] arr, int n) {
            long[] res = new long[n];
            Stack<Long> st = new Stack<>();
            for (int i = n - 1; i >= 0; i--) {
                while (!st.isEmpty() && st.peek() <= arr[i]) st.pop();
                res[i] = st.isEmpty() ? -1 : st.peek();
                st.push(arr[i]);
            }
            return res;
        }

        // left-to-right, indices on stack
        public static long[] nextLargerIndexed(long[] arr, int n) {
            long[] res = new long[n];
            Arrays.fill(res, -1);
            Stack<Integer> st = new Stack<>();
            for (int i = 0; i < n; i++) {
                while (!st.isEmpty() && arr[st.peek()] < arr[i]) res[st.pop()] = arr[i];
                st.push(i);
            }
            return res;
        }
    }

    // O(n^2) oracle
    static long[] brute(long[] a) {
        int n = a.length;
        long[] res = new long[n];
        for (int i = 0; i < n; i++) {
            res[i] = -1;
            for (int j = i + 1; j < n; j++)
                if (a[j] > a[i]) { res[i] = a[j]; break; }
        }
        return res;
    }

    static void run(String label, long[] a) {
        long[] s1 = Solution.nextLargerElement(a, a.length);
        long[] s2 = Solution.nextLargerIndexed(a, a.length);
        long[] exp = brute(a);
        boolean ok = Arrays.equals(s1, exp) && Arrays.equals(s2, exp);
        System.out.printf("%-20s %-22s -> %-24s %s%n",
                label, Arrays.toString(a), Arrays.toString(s1), ok ? "✓" : "✗ MISMATCH");
    }

    public static void main(String[] args) {
        run("GFG sample",     new long[]{1, 3, 2, 4});
        run("classic",        new long[]{4, 5, 2, 25});
        run("strictly desc",  new long[]{5, 4, 3, 2, 1});
        run("strictly asc",   new long[]{1, 2, 3, 4, 5});
        run("all equal",      new long[]{7, 7, 7});
        run("single element", new long[]{42});
        run("with duplicates",new long[]{2, 2, 3, 1, 3});
        run("valley",         new long[]{6, 1, 2, 8, 3});
        run("max at front",   new long[]{9, 1, 2, 3});
        run("max at back",    new long[]{1, 2, 3, 9});
    }
}

  //T.C:O(n)
 //S.C:O(n) for the stack
//Monotonic Decreasing Stack (Right-to-Left Scan) approach