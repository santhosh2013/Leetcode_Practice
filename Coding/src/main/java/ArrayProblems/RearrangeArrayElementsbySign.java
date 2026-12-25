package ArrayProblems;

import java.util.*;

public class RearrangeArrayElementsbySign {

    public static void main(String[] args) {
        System.out.println("Test 1: " + Arrays.toString(
                rearrangeArray(new int[]{3, 1, -2, -5, 2, -4})));

        System.out.println("Test 2: " + Arrays.toString(
                rearrangeArray(new int[]{-1, 1})));

        System.out.println("Test 3: " + Arrays.toString(
                rearrangeArray(new int[]{1, -1, 2, -2, 3, -3})));

        System.out.println("Test 4: " + Arrays.toString(
                rearrangeArray(new int[]{-5, 5})));
    }

    public static int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int posIndex = 0, negIndex = 1;

        for (int num : nums) {
            if (num > 0) {
                result[posIndex] = num;
                posIndex += 2;
            } else {
                result[negIndex] = num;
                negIndex += 2;
            }
        }
        return result;
    }
}

   //2149
  //T.C:O(n)
 //S.C:O(n)
//Two-Pointer Placement approach