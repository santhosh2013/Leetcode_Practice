package Greedy;

import java.util.*;

public class NonoverlappingIntervals {

    public static void main(String[] args) {
        System.out.println("Test 1: " + eraseOverlapIntervals(
                new int[][]{{1,2},{2,3},{3,4},{1,3}}));
        System.out.println("Test 2: " + eraseOverlapIntervals(
                new int[][]{{1,2},{1,2},{1,2}}));
        System.out.println("Test 3: " + eraseOverlapIntervals(
                new int[][]{{1,2},{2,3}}));
        System.out.println("Test 4: " + eraseOverlapIntervals(
                new int[][]{{1,100},{11,22},{1,11},{2,12}}));
    }

    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 0;
        int prevEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < prevEnd) {
                count++;
            } else {
                prevEnd = intervals[i][1];
            }
        }

        return count;
    }
}

   //435
  //T.C:O(n log n)
 //S.C:O(1)
//Greedy (Sort by End, Activity Selection) approach