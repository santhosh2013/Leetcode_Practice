package ArrayProblems;

import java.util.*;

public class Missingandrepeatingnumbers {

    public static void main(String[] args) {
        System.out.println("Test 1: " + Arrays.toString(
                missingAndRepeating(new ArrayList<>(Arrays.asList(6,4,3,5,5,1)), 6)));

        System.out.println("Test 2: " + Arrays.toString(
                missingAndRepeating(new ArrayList<>(Arrays.asList(1,3,3)), 3)));

        System.out.println("Test 3: " + Arrays.toString(
                missingAndRepeating(new ArrayList<>(Arrays.asList(2,2)), 2)));
    }

    public static int[] missingAndRepeating(ArrayList<Integer> arr, int n) {
        long N = n;
        long sumN   = N * (N + 1) / 2;
        long sumSqN = N * (N + 1) * (2 * N + 1) / 6;

        long sumArr = 0, sumSqArr = 0;
        for (int x : arr) {
            sumArr   += x;
            sumSqArr += (long) x * x;
        }

        long diff1 = sumArr - sumN;
        long diff2 = sumSqArr - sumSqN;
        long sumRM = diff2 / diff1;

        long R = (diff1 + sumRM) / 2;
        long M = R - diff1;
        return new int[]{ (int) M, (int) R };
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Math (Sum + Sum of Squares) approach