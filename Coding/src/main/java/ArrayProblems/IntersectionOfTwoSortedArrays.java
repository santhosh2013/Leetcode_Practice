package ArrayProblems;

import java.util.*;

public class IntersectionOfTwoSortedArrays {

    public static ArrayList<Integer> findArrayIntersection(ArrayList<Integer> arr1, int n, ArrayList<Integer> arr2, int m) {
        ArrayList<Integer> arr = new ArrayList<>();
        int i = 0, j = 0;

        while (i < n && j < m) {
            if (arr1.get(i).equals(arr2.get(j))) {
                arr.add(arr1.get(i));
                i++;
                j++;
            } else if (arr1.get(i) < arr2.get(j)) {
                i++;
            } else {
                j++;
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        ArrayList<Integer> a1 = new ArrayList<>(Arrays.asList(1, 2, 2, 3, 4));
        ArrayList<Integer> b1 = new ArrayList<>(Arrays.asList(2, 2, 4, 5));
        System.out.println("Test 1: " + findArrayIntersection(a1, a1.size(), b1, b1.size()));

        ArrayList<Integer> a2 = new ArrayList<>(Arrays.asList(1, 2, 3));
        ArrayList<Integer> b2 = new ArrayList<>(Arrays.asList(4, 5, 6));
        System.out.println("Test 2: " + findArrayIntersection(a2, a2.size(), b2, b2.size()));

        ArrayList<Integer> a3 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        ArrayList<Integer> b3 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        System.out.println("Test 3: " + findArrayIntersection(a3, a3.size(), b3, b3.size()));

        ArrayList<Integer> a4 = new ArrayList<>(Arrays.asList(1, 1, 1));
        ArrayList<Integer> b4 = new ArrayList<>(Arrays.asList(1, 1));
        System.out.println("Test 4: " + findArrayIntersection(a4, a4.size(), b4, b4.size()));

        ArrayList<Integer> a5 = new ArrayList<>();
        ArrayList<Integer> b5 = new ArrayList<>(Arrays.asList(1, 2));
        System.out.println("Test 5: " + findArrayIntersection(a5, a5.size(), b5, b5.size()));
    }
}

  //T.C: O(n + m)
 //S.C: O(min(n, m)) output, O(1) auxiliary
//Two Pointers approach