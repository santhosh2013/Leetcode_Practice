package ArrayProblems;

import java.util.Arrays;

public class MoveZeroestoEnd {

    public static int[] moveZeros(int n, int[] a) {
        int slow = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                a[slow++] = a[i];
            }
        }
        while (slow < a.length) {
            a[slow++] = 0;
        }
        return a;
    }

    public static void main(String[] args) {
        int[] a1 = {0, 1, 0, 3, 12};
        System.out.println("Test 1: " + Arrays.toString(moveZeros(a1.length, a1)));

        int[] a2 = {0};
        System.out.println("Test 2: " + Arrays.toString(moveZeros(a2.length, a2)));

        int[] a3 = {1, 2, 3};
        System.out.println("Test 3: " + Arrays.toString(moveZeros(a3.length, a3)));

        int[] a4 = {0, 0, 1};
        System.out.println("Test 4: " + Arrays.toString(moveZeros(a4.length, a4)));

        int[] a5 = {1, 0, 2, 0, 3, 0};
        System.out.println("Test 5: " + Arrays.toString(moveZeros(a5.length, a5)));
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Two Pointers (Copy + Fill) approach