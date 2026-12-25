package Problems;

import java.util.Arrays;

public class MedianofRowWiseSortedMatrix {

    static class Solution {
        static int countSmallerThanEqualToMid(int[] row, int mid) {
            int l = 0, h = row.length - 1;
            while (l <= h) {
                int md = (l + h) >> 1;
                if (row[md] <= mid) l = md + 1;
                else h = md - 1;
            }
            return l;
        }

        static int findMedian(int[][] A) {
            int n = A.length, m = A[0].length;
            int low = 1, high = (int) 1e9;
            while (low <= high) {
                int mid = (low + high) >> 1;
                int cnt = 0;
                for (int i = 0; i < n; i++) cnt += countSmallerThanEqualToMid(A[i], mid);
                if (cnt <= (n * m) / 2) low = mid + 1;
                else high = mid - 1;
            }
            return low;
        }
    }

    // O(n*m log(n*m)) reference: flatten + sort
    static int brute(int[][] A) {
        int n = A.length, m = A[0].length;
        int[] flat = new int[n * m];
        int k = 0;
        for (int[] row : A) for (int v : row) flat[k++] = v;
        Arrays.sort(flat);
        return flat[(n * m) / 2];
    }

    static void run(String label, int[][] a) {
        int got = Solution.findMedian(a), exp = brute(a);
        System.out.printf("%-22s -> %-5d (expected %-5d) %s%n",
                label, got, exp, got == exp ? "✓" : "✗ MISMATCH");
    }

    public static void main(String[] args) {
        run("3x3 classic", new int[][]{
                {1,3,5},
                {2,6,9},
                {3,6,7}});                       // 5

        run("3x3 GFG sample", new int[][]{
                {1,3,8},
                {2,3,4},
                {1,2,5}});                       // 3

        run("1x1", new int[][]{{7}});        // 7

        run("1x5 single row", new int[][]{
                {1,2,3,4,5}});                   // 3

        run("5x1 single col", new int[][]{
                {1},{2},{3},{4},{5}});           // 3

        run("all identical", new int[][]{
                {4,4,4},
                {4,4,4},
                {4,4,4}});                       // 4

        run("3x3 wide range", new int[][]{
                {1, 1000, 1000000},
                {2, 2000, 2000000},
                {3, 3000, 3000000}});            // 1000
    }
}

  //T.C:O(32 × n × log m)
 //S.C:O(1)
//Binary Search on Answer Value + Per-Row Upper-Bound Counting approach