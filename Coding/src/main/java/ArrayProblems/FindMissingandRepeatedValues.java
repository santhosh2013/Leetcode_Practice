package ArrayProblems;

import java.util.*;

public class FindMissingandRepeatedValues {

    public static void main(String[] args) {
        System.out.println("Test 1: " + Arrays.toString(
                findMissingAndRepeatedValues(new int[][]{{1,3},{2,2}})));

        System.out.println("Test 2: " + Arrays.toString(
                findMissingAndRepeatedValues(new int[][]{{9,1,7},{8,9,2},{3,4,6}})));
    }

    public static int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        long total = (long) n * n;

        long sumN   = total * (total + 1) / 2;
        long sumSqN = total * (total + 1) * (2 * total + 1) / 6;

        long sumGrid = 0, sumSqGrid = 0;
        for (int[] row : grid) {
            for (int x : row) {
                sumGrid   += x;
                sumSqGrid += (long) x * x;
            }
        }

        long diff1 = sumGrid - sumN;
        long diff2 = sumSqGrid - sumSqN;
        long sumRM = diff2 / diff1;

        long R = (diff1 + sumRM) / 2;
        long M = R - diff1;
        return new int[]{ (int) R, (int) M };
    }
}

   //2965
  //T.C:O(n²)
 //S.C:O(1)
//Math (Sum + Sum of Squares) approach