package ArrayProblems;

import java.util.*;

public class CountSubarrayswithGivenXOR {
    public static void main(String[] args) {
        System.out.println("Test 1: " + subarrayXor(new int[]{4, 2, 2, 6, 4}, 6));
        System.out.println("Test 2: " + subarrayXor(new int[]{5, 6, 7, 8, 9}, 5));
        System.out.println("Test 3: " + subarrayXor(new int[]{1, 1, 1, 1}, 0));
    }

    static long subarrayXor(int arr[], int k) {
        long c = 0;
        HashMap<Integer, Integer> f = new HashMap<>();
        int x = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            x = x ^ arr[i];
            c += f.getOrDefault(x ^ k, 0);
            if (x == k) c++;
            f.put(x, f.getOrDefault(x, 0) + 1);
        }
        return c;
    }
}

  //T.C:O(n)
 //S.C:O(n)
//Prefix XOR + HashMap approach