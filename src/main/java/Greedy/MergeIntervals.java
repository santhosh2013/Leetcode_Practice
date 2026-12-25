package Greedy;

import java.util.*;

public class MergeIntervals {

    public static void main(String[] args) {
        int[][] t1 = {{1,3},{2,6},{8,10},{15,18}};
        System.out.println("Test 1: " + Arrays.deepToString(merge(t1)));

        int[][] t2 = {{1,4},{4,5}};
        System.out.println("Test 2: " + Arrays.deepToString(merge(t2)));

        int[][] t3 = {{1,4},{2,3}};
        System.out.println("Test 3: " + Arrays.deepToString(merge(t3)));
    }

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        for (int[] interval : intervals) {
            if (merged.isEmpty()
                    || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                merged.get(merged.size() - 1)[1] =
                        Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }
}

   //56
  //T.C:O(n log n)
 //S.C:O(n)
//Sorting + Greedy One-Pass Merge approach