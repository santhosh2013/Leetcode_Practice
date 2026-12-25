package Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AllocateBooks {

    static class Solution {
        public static int findPages(ArrayList<Integer> arr, int n, int m) {
            if (m > n) return -1;

            int low = Integer.MIN_VALUE, high = 0;
            for (int x : arr) { low = Math.max(low, x); high += x; }

            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (countStudents(arr, mid) <= m) high = mid - 1;
                else low = mid + 1;
            }
            return low;
        }

        private static int countStudents(ArrayList<Integer> arr, int limit) {
            int students = 1;
            long pages = 0;
            for (int x : arr) {
                if (pages + x <= limit) pages += x;
                else { students++; pages = x; }
            }
            return students;
        }
    }

    // brute force: try every limit from max..sum (small inputs only)
    static int brute(List<Integer> arr, int m) {
        if (m > arr.size()) return -1;
        int max = 0, sum = 0;
        for (int x : arr) { max = Math.max(max, x); sum += x; }
        for (int limit = max; limit <= sum; limit++) {
            int st = 1; long p = 0;
            for (int x : arr) { if (p + x <= limit) p += x; else { st++; p = x; } }
            if (st <= m) return limit;
        }
        return -1;
    }

    static void run(String label, int[] a, int m) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int x : a) list.add(x);
        int got = Solution.findPages(list, a.length, m);
        int exp = brute(list, m);
        System.out.printf("%-24s m=%-4d -> %-11d (expected %-11d) %s%n",
                label, m, got, exp, got == exp ? "✓" : "✗ MISMATCH");
    }

    public static void main(String[] args) {
        run("sample 1", new int[]{12, 34, 67, 90}, 2);        // 113
        run("sample 2", new int[]{25, 46, 28, 49, 24}, 4);    // 71
        run("m > n (impossible)", new int[]{10, 20}, 5);      // -1
        run("m == n (one each)", new int[]{10, 20, 30}, 3);   // 30 = max
        run("m == 1 (all to one)", new int[]{10, 20, 30}, 1); // 60 = sum
        run("all equal", new int[]{5, 5, 5, 5}, 2);           // 10
        run("one huge book", new int[]{1, 1, 1, 1000}, 2);    // 1000
        run("two books two students", new int[]{7, 3}, 2);    // 7
        run("descending", new int[]{90, 67, 34, 12}, 2);      // 102
        run("m=n-1", new int[]{1, 2, 3, 4, 5}, 4);            // 5
    }
}

  //T.C:O(n log S)
 //S.C:O(1)
//Binary Search on Answer Space + Greedy Feasibility Check approach