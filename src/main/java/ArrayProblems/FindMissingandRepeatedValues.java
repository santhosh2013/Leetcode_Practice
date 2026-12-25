package ArrayProblems;

import java.util.*;

public class FindMissingandRepeatedValues {

    public static void main(String[] args) {
        System.out.println("Test 1: " + Arrays.toString(
                findMissingAndRepeatedValues(new int[][]{{1,3},{2,2}})));
        System.out.println("Test 2: " + Arrays.toString(
                findMissingAndRepeatedValues(new int[][]{{9,1,7},{8,9,2},{3,4,6}})));
        System.out.println("Test 3: " + Arrays.toString(
                findMissingAndRepeatedValues(new int[][]{{1,1},{3,4}})));
    }

    public static int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        long total = (long) n * n;

        long s   = total * (total + 1) / 2;
        long ssq = total * (total + 1) * (2 * total + 1) / 6;

        for (int[] row : grid) {
            for (int v : row) {
                s   -= v;
                ssq -= (long) v * v;
            }
        }

        long missing   = (s + ssq / s) / 2;
        long repeating = missing - s;

        return new int[]{(int) repeating, (int) missing};
    }
}

   //2965
  //T.C:O(n²)
 //S.C:O(1)
//Math (Sum + Sum of Squares) approach