package ArrayProblems;

import java.util.*;

public class LinearSearch {

    public static int linearSearch(int n, int num, int[] arr) {
        for (int i = 0; i < n; i++) {
            if (arr[i] == num) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a1 = {4, 2, 7, 1, 9};
        System.out.println("Test 1: " + linearSearch(a1.length, 7, a1));

        System.out.println("Test 2: " + linearSearch(a1.length, 5, a1));

        System.out.println("Test 3: " + linearSearch(a1.length, 4, a1));

        System.out.println("Test 4: " + linearSearch(a1.length, 9, a1));

        int[] a2 = {5, 3, 5, 8};
        System.out.println("Test 5: " + linearSearch(a2.length, 5, a2));

        int[] a3 = {};
        System.out.println("Test 6: " + linearSearch(a3.length, 1, a3));
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Sequential Scan with Early Return approach