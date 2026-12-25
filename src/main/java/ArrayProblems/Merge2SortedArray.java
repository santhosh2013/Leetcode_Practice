package ArrayProblems;

import java.util.*;

public class Merge2SortedArray {

    public static List<Integer> sortedArray(int[] a, int[] b) {
        List<Integer> union = new ArrayList<>();
        int i = 0, j = 0;
        int n = a.length, m = b.length;

        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                if (union.isEmpty() || union.get(union.size() - 1) != a[i]) {
                    union.add(a[i]);
                }
                i++;
            } else {
                if (union.isEmpty() || union.get(union.size() - 1) != b[j]) {
                    union.add(b[j]);
                }
                j++;
            }
        }
        while (i < n) {
            if (union.isEmpty() || union.get(union.size() - 1) != a[i]) {
                union.add(a[i]);
            }
            i++;
        }
        while (j < m) {
            if (union.isEmpty() || union.get(union.size() - 1) != b[j]) {
                union.add(b[j]);
            }
            j++;
        }
        return union;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4, 6};
        int[] b1 = {2, 3, 5};
        System.out.println("Test 1: " + sortedArray(a1, b1));

        int[] a2 = {1, 2, 3};
        int[] b2 = {4, 5, 6};
        System.out.println("Test 2: " + sortedArray(a2, b2));

        int[] a3 = {2, 2, 3};
        int[] b3 = {2, 3, 3};
        System.out.println("Test 3: " + sortedArray(a3, b3));

        int[] a4 = {};
        int[] b4 = {1, 2, 3};
        System.out.println("Test 4: " + sortedArray(a4, b4));

        int[] a5 = {5};
        int[] b5 = {5};
        System.out.println("Test 5: " + sortedArray(a5, b5));
    }
}

  //T.C:O(n + m)
 //S.C:O(n + m) output, O(1) auxiliary
//Two Pointers (Merge Step) approach