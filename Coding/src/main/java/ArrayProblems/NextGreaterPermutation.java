package ArrayProblems;

import java.util.*;

public class NextGreaterPermutation {

    public static void main(String[] args) {
        System.out.println("Test 1: " + nextGreaterPermutation(
                new ArrayList<>(Arrays.asList(1, 3, 2))));

        System.out.println("Test 2: " + nextGreaterPermutation(
                new ArrayList<>(Arrays.asList(3, 1, 2))));

        System.out.println("Test 3: " + nextGreaterPermutation(
                new ArrayList<>(Arrays.asList(3, 2, 1))));

        System.out.println("Test 4: " + nextGreaterPermutation(
                new ArrayList<>(Arrays.asList(1, 2, 3))));

        System.out.println("Test 5: " + nextGreaterPermutation(
                new ArrayList<>(Arrays.asList(1, 1, 5))));
    }

    public static List<Integer> nextGreaterPermutation(List<Integer> a) {
        int n = a.size();

        int pivot = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (a.get(i) < a.get(i + 1)) {
                pivot = i;
                break;
            }
        }

        if (pivot != -1) {
            for (int i = n - 1; i > pivot; i--) {
                if (a.get(i) > a.get(pivot)) {
                    Collections.swap(a, i, pivot);
                    break;
                }
            }
        }

        reverse(a, pivot + 1, n - 1);
        return a;
    }

    private static void reverse(List<Integer> a, int left, int right) {
        while (left < right) {
            Collections.swap(a, left, right);
            left++;
            right--;
        }
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Pivot-Swap-Reverse approach