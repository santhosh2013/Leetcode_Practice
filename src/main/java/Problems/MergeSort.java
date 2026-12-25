package Problems;

import java.util.Arrays;
import java.util.Random;

public class MergeSort {
    //Main
    static class Solution {
        static void merge(int[] arr, int low, int mid, int high) {
            int[] temp = new int[high - low + 1];
            int left = low, right = mid + 1, index = 0;
            while (left <= mid && right <= high) {
                if (arr[left] <= arr[right]) temp[index++] = arr[left++];
                else                         temp[index++] = arr[right++];
            }
            while (left  <= mid)  temp[index++] = arr[left++];
            while (right <= high) temp[index++] = arr[right++];
            for (int i = low; i <= high; i++) arr[i] = temp[i - low];
        }

        static void mS(int[] arr, int low, int high) {
            if (low >= high) return;
            int mid = low + (high - low) / 2;
            mS(arr, low, mid);
            mS(arr, mid + 1, high);
            merge(arr, low, mid, high);
        }

        public static void mergeSort(int[] arr, int n) { mS(arr, 0, n - 1); }
    }

    static void run(String label, int[] a) {
        int[] expected = a.clone();
        Arrays.sort(expected);                       // oracle
        int[] got = a.clone();
        Solution.mergeSort(got, got.length);
        System.out.printf("%-22s %-28s -> %-28s %s%n",
                label, Arrays.toString(a), Arrays.toString(got),
                Arrays.equals(got, expected) ? "✓" : "✗ MISMATCH");
    }

    public static void main(String[] args) {
        run("basic",            new int[]{4, 2, 1, 3});
        run("empty array",      new int[]{});                  // ️ crashes with low==high
        run("single element",   new int[]{7});
        run("two elements",     new int[]{2, 1});
        run("already sorted",   new int[]{1, 2, 3, 4, 5});
        run("reverse sorted",   new int[]{5, 4, 3, 2, 1});
        run("all duplicates",   new int[]{3, 3, 3, 3});
        run("with negatives",   new int[]{-3, 5, -1, 0, 2});
        run("odd length",       new int[]{9, 1, 8, 2, 7});
        run("large duplicates", new int[]{5, 1, 5, 1, 5, 1});

        // random stress test
        Random rnd = new Random(11);
        boolean ok = true;
        for (int t = 0; t < 3000; t++) {
            int[] a = new int[rnd.nextInt(20)];
            for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(41) - 20;
            int[] exp = a.clone(); Arrays.sort(exp);
            int[] got = a.clone(); Solution.mergeSort(got, got.length);
            if (!Arrays.equals(got, exp)) ok = false;
        }
        System.out.println("\nrandom stress (3000 cases): " + (ok ? "ALL PASS ✓" : "FAILED ✗"));

        // stability check on objects
        System.out.println("\n-- stability demo (sort pairs by first key) --");
        int[][] pairs = {{2,'a'}, {1,'b'}, {2,'c'}, {1,'d'}};
        System.out.println("   before: " + fmt(pairs));
        mergeSortPairs(pairs, 0, pairs.length - 1);
        System.out.println("   after:  " + fmt(pairs) + "   (a before c, b before d = STABLE ✓)");

        // performance sanity
        int[] big = new Random(3).ints(2_000_000, 0, 1_000_000).toArray();
        long t0 = System.nanoTime();
        Solution.mergeSort(big, big.length);
        System.out.printf("%n2,000,000 elements sorted in %.0f ms%n", (System.nanoTime()-t0)/1e6);
        System.out.println("sorted correctly: " + isSorted(big));
    }

    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i-1] > a[i]) return false;
        return true;
    }

    static String fmt(int[][] p) {
        StringBuilder sb = new StringBuilder();
        for (int[] x : p) sb.append("(").append(x[0]).append(",").append((char)x[1]).append(") ");
        return sb.toString().trim();
    }

    static void mergeSortPairs(int[][] a, int low, int high) {
        if (low >= high) return;
        int mid = low + (high - low) / 2;
        mergeSortPairs(a, low, mid);
        mergeSortPairs(a, mid + 1, high);
        int[][] temp = new int[high - low + 1][];
        int l = low, r = mid + 1, k = 0;
        while (l <= mid && r <= high)
            temp[k++] = (a[l][0] <= a[r][0]) ? a[l++] : a[r++];   // <= keeps left first
        while (l <= mid)  temp[k++] = a[l++];
        while (r <= high) temp[k++] = a[r++];
        for (int i = low; i <= high; i++) a[i] = temp[i - low];
    }
}

  //T.C:O(n log n) — best, average, and worst
 //S.C:O(n) auxiliary + O(log n) call stack
//Top-Down Recursive Merge Sort (Divide & Conquer) approach