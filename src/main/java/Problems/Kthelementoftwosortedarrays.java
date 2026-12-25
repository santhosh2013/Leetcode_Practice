package Problems;

import java.util.Arrays;

public class Kthelementoftwosortedarrays {

    static class Solution {
        public int kthElement(int[] arr1, int[] arr2, int n, int m, int k) {
            if (n > m) return kthElement(arr2, arr1, m, n, k);

            int low = Math.max(0, k - m), high = Math.min(k, n);
            while (low <= high) {
                int cut1 = (low + high) >> 1;
                int cut2 = k - cut1;

                int l1 = (cut1 == 0) ? Integer.MIN_VALUE : arr1[cut1 - 1];
                int l2 = (cut2 == 0) ? Integer.MIN_VALUE : arr2[cut2 - 1];
                int r1 = (cut1 == n) ? Integer.MAX_VALUE : arr1[cut1];
                int r2 = (cut2 == m) ? Integer.MAX_VALUE : arr2[cut2];

                if (l1 <= r2 && l2 <= r1) return Math.max(l1, l2);
                else if (l1 > r2) high = cut1 - 1;
                else low = cut1 + 1;
            }
            return 1;
        }
    }

    // O((n+m) log(n+m)) oracle
    static int brute(int[] a, int[] b, int k) {
        int[] all = new int[a.length + b.length];
        System.arraycopy(a, 0, all, 0, a.length);
        System.arraycopy(b, 0, all, a.length, b.length);
        Arrays.sort(all);
        return all[k - 1];
    }

    static void run(String label, int[] a, int[] b, int k) {
        int got = new Solution().kthElement(a, b, a.length, b.length, k);
        int exp = brute(a, b, k);
        System.out.printf("%-24s k=%-3d -> %-6d (expected %-6d) %s%n",
                label, k, got, exp, got == exp ? "✓" : "✗ MISMATCH");
    }

    public static void main(String[] args) {
        run("classic",        new int[]{2,3,6,7,9}, new int[]{1,4,8,10}, 5);   // 6
        run("k=1 (minimum)",  new int[]{2,3,6,7,9}, new int[]{1,4,8,10}, 1);   // 1
        run("k=n+m (maximum)",new int[]{2,3,6,7,9}, new int[]{1,4,8,10}, 9);   // 10
        run("arr1 empty",     new int[]{},          new int[]{1,2,3,4,5}, 3);  // 3
        run("arr2 empty",     new int[]{1,2,3},     new int[]{},          2);  // 2
        run("no overlap",     new int[]{1,2,3},     new int[]{100,200},   4);  // 100
        run("reverse overlap",new int[]{100,200},   new int[]{1,2,3},     4);  // 100
        run("all duplicates", new int[]{5,5,5},     new int[]{5,5},       3);  // 5
        run("very lopsided",  new int[]{1},         new int[]{2,3,4,5,6,7,8}, 6); // 6
        run("k inside arr2 only", new int[]{10,20}, new int[]{1,2,3,4,5}, 3);  // 3
    }
}

  //T.C:O(log(min(n,m)))
 //S.C:O(1)
//Binary Search on Partition (Median-of-Two-Arrays Generalisation) approach