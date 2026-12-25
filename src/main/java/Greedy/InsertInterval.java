package Greedy;

import java.util.*;

public class InsertInterval {

    public static void main(String[] args) {
        int[][] t1 = {{1,3},{6,9}};
        System.out.println("Test 1: " +
                Arrays.deepToString(insert(t1, new int[]{2,5})));

        int[][] t2 = {{1,2},{3,5},{6,7},{8,10},{12,16}};
        System.out.println("Test 2: " +
                Arrays.deepToString(insert(t2, new int[]{4,8})));

        int[][] t3 = {};
        System.out.println("Test 3: " +
                Arrays.deepToString(insert(t3, new int[]{5,7})));
    }

    public static int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0, n = intervals.length;

        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }

        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);

        while (i < n) {
            result.add(intervals[i]);
            i++;
        }

        return result.toArray(new int[result.size()][]);
    }
}

   //57
  //T.C:O(n)
 //S.C:O(n)
//Three-Phase Linear Sweep approach