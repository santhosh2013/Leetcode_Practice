package ArrayProblems;

import java.util.*;

public class SubarrayswithXORK {

    public static void main(String[] args) {
        System.out.println("Test 1: " + subarraysWithSumK(new int[]{1,2,3,2}, 2));
        System.out.println("Test 2: " + subarraysWithSumK(new int[]{1,2,3,3}, 3));
        System.out.println("Test 3: " + subarraysWithSumK(new int[]{1,3,3,3,5}, 6));
        System.out.println("Test 4: " + subarraysWithSumK(new int[]{4,2,2,6,4}, 6));
    }

    public static int subarraysWithSumK(int[] a, int b) {
        Map<Integer, Integer> freq = new HashMap<>();
        int prefixXor = 0, count = 0;
        freq.put(0, 1);

        for (int num : a) {
            prefixXor ^= num;
            int needed = prefixXor ^ b;
            if (freq.containsKey(needed)) {
                count += freq.get(needed);
            }
            freq.put(prefixXor, freq.getOrDefault(prefixXor, 0) + 1);
        }
        return count;
    }
}

  //S.C:O(n)
 //T.C:O(n)
//Prefix XOR + HashMap approach