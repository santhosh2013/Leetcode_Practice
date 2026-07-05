package ArrayProblems;

import java.util.*;

public class CountAllSubarraysWithGivenSum {

    public static void main(String[] args) {
        System.out.println("Test 1: " + findAllSubarraysWithGivenSum(new int[]{3,1,2,4}, 6));
        System.out.println("Test 2: " + findAllSubarraysWithGivenSum(new int[]{1,2,3}, 3));
        System.out.println("Test 3: " + findAllSubarraysWithGivenSum(new int[]{1,2,3}, 7));
        System.out.println("Test 4: " + findAllSubarraysWithGivenSum(new int[]{6,3,5,2}, 9));
        System.out.println("Test 5: " + findAllSubarraysWithGivenSum(new int[]{1,-1,0}, 0));
        System.out.println("Test 6: " + findAllSubarraysWithGivenSum(new int[]{0,0,0}, 0));
    }

    public static int findAllSubarraysWithGivenSum(int[] arr, int s) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        int prefixSum = 0, count = 0;

        for (int num : arr) {
            prefixSum += num;
            if (prefixCount.containsKey(prefixSum - s)) {
                count += prefixCount.get(prefixSum - s);
            }
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }
}

  //T.C:O(n)
 //S.C:O(n)
//Prefix Sum + HashMap approach