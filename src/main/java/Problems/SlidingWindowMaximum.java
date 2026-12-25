package Problems;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {

    static class Solution {
        public int[] maxSlidingWindow(int[] a, int k) {
            int n = a.length;
            int[] r = new int[n - k + 1];
            int ri = 0;
            Deque<Integer> q = new ArrayDeque<>();
            for (int i = 0; i < n; i++) {
                if (!q.isEmpty() && q.peek() == i - k) q.poll();
                while (!q.isEmpty() && a[q.peekLast()] < a[i]) q.pollLast();
                q.offer(i);
                if (i >= k - 1) r[ri++] = a[q.peek()];
            }
            return r;
        }
    }

    // O(n*k) oracle
    static int[] brute(int[] a, int k) {
        int[] r = new int[a.length - k + 1];
        for (int i = 0; i + k <= a.length; i++) {
            int max = a[i];
            for (int j = i; j < i + k; j++) max = Math.max(max, a[j]);
            r[i] = max;
        }
        return r;
    }

    static void run(String label, int[] a, int k) {
        int[] got = new Solution().maxSlidingWindow(a, k);
        int[] exp = brute(a, k);
        System.out.printf("%-22s k=%-3d %-26s -> %-26s %s%n",
                label, k, Arrays.toString(a), Arrays.toString(got),
                Arrays.equals(got, exp) ? "✓" : "✗ MISMATCH " + Arrays.toString(exp));
    }

    public static void main(String[] args) {
        run("LC 239 sample",   new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3);
        run("single element",  new int[]{1}, 1);
        run("k = 1 (identity)",new int[]{9, 2, 7, 4}, 1);
        run("k = n (whole)",   new int[]{4, 1, 8, 2}, 4);
        run("strictly asc",    new int[]{1, 2, 3, 4, 5}, 2);
        run("strictly desc",   new int[]{5, 4, 3, 2, 1}, 2);
        run("all equal",       new int[]{3, 3, 3, 3}, 2);
        run("all negative",    new int[]{-5, -2, -8, -1}, 2);
        run("duplicates",      new int[]{2, 2, 1, 2, 2}, 3);
        run("max leaves early",new int[]{9, 1, 1, 1, 1}, 2);

        // random stress test
        java.util.Random rnd = new java.util.Random(7);
        boolean ok = true;
        for (int t = 0; t < 3000; t++) {
            int n = 1 + rnd.nextInt(12);
            int k = 1 + rnd.nextInt(n);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(21) - 10;
            if (!Arrays.equals(new Solution().maxSlidingWindow(a, k), brute(a, k))) ok = false;
        }
        System.out.println("\nrandom stress (3000 cases): " + (ok ? "ALL PASS ✓" : "FAILED ✗"));
    }
}

   //239
  //T.C:O(n)
 //S.C:O(k) (deque holds at most 'k' indices)
//Monotonic Decreasing Deque (Sliding Window) approach

//peek (points first item of queue), poll (retrieve and remove first item), offer (add item at tail of the queue)
//peekLast (points last item of double-ended queue), pollLast (retrieve and remove last item of double-ended queue)

