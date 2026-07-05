package ArrayProblems;

import java.util.Arrays;

public class SecondLargestNumber {

    public static int[] getSecondOrderElements(int n, int[] a) {
        int largest = Integer.MIN_VALUE;
        int s_largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        int s_smallest = Integer.MAX_VALUE;
        for (int i : a) {
            if (i > largest) {
                s_largest = largest;
                largest = i;
            } else if (i > s_largest && i != largest) {
                s_largest = i;
            }
            if (i < smallest) {
                s_smallest = smallest;
                smallest = i;
            } else if (i < s_smallest && i != smallest) {
                s_smallest = i;
            }
        }
        int[] arr = new int[2];
        arr[0] = s_largest;
        arr[1] = s_smallest;
        return arr;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 4, 6, 7, 5};
        System.out.println("Test 1: " + Arrays.toString(
                getSecondOrderElements(a1.length, a1)));

        int[] a2 = {10, 5, 8};
        System.out.println("Test 2: " + Arrays.toString(
                getSecondOrderElements(a2.length, a2)));

        int[] a3 = {3, 7};
        System.out.println("Test 3: " + Arrays.toString(
                getSecondOrderElements(a3.length, a3)));

        int[] a4 = {-3, -1, -7, -2};
        System.out.println("Test 4: " + Arrays.toString(
                getSecondOrderElements(a4.length, a4)));

        int[] a5 = {5, 5, 3, 9, 9};
        System.out.println("Test 5: " + Arrays.toString(
                getSecondOrderElements(a5.length, a5)));
    }
}

//T.C:O(n)
//S.C:O(1)