package ArrayProblems;

import java.util.*;

public class SortAnArrayof0s1sand2s {

    public static void sortArray(ArrayList<Integer> arr, int n) {
        int low = 0, mid = 0, high = n - 1;

        while (mid <= high) {
            int val = arr.get(mid);
            if (val == 0) {
                Collections.swap(arr, low, mid);
                low++;
                mid++;
            } else if (val == 1) {
                mid++;
            } else {
                Collections.swap(arr, mid, high);
                high--;
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> a1 = new ArrayList<>(Arrays.asList(0, 2, 1, 2, 0, 1));
        sortArray(a1, a1.size());
        System.out.println("Test 1: " + a1);

        ArrayList<Integer> a2 = new ArrayList<>(Arrays.asList(2, 2, 2, 1, 0));
        sortArray(a2, a2.size());
        System.out.println("Test 2: " + a2);

        ArrayList<Integer> a3 = new ArrayList<>(Arrays.asList(0, 0, 0));
        sortArray(a3, a3.size());
        System.out.println("Test 3: " + a3);

        ArrayList<Integer> a4 = new ArrayList<>(Arrays.asList(1, 0, 2, 1, 0, 2, 1));
        sortArray(a4, a4.size());
        System.out.println("Test 4: " + a4);

        ArrayList<Integer> a5 = new ArrayList<>(Arrays.asList(2));
        sortArray(a5, a5.size());
        System.out.println("Test 5: " + a5);
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Dutch National Flag approach