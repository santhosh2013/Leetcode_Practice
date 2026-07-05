package ArrayProblems;

import java.util.*;

public class RemoveDuplicatesfromSortedArray {

    public static void main(String[] args) {
        int[] n1 = {1, 1, 2};
        int k1 = removeDuplicates(n1);
        System.out.println("Test 1: k=" + k1 + ", nums="
                + Arrays.toString(Arrays.copyOf(n1, k1)));

        int[] n2 = {0,0,1,1,1,2,2,3,3,4};
        int k2 = removeDuplicates(n2);
        System.out.println("Test 2: k=" + k2 + ", nums="
                + Arrays.toString(Arrays.copyOf(n2, k2)));

        int[] n3 = {5};
        int k3 = removeDuplicates(n3);
        System.out.println("Test 3: k=" + k3 + ", nums="
                + Arrays.toString(Arrays.copyOf(n3, k3)));

        int[] n4 = {2, 2, 2, 2};
        int k4 = removeDuplicates(n4);
        System.out.println("Test 4: k=" + k4 + ", nums="
                + Arrays.toString(Arrays.copyOf(n4, k4)));
    }

    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int slow = 0;
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast];
            }
        }
        return slow + 1;
    }
}

   //26
  //T.C:O(n)
 //S.C:O(1)
//Two Pointers (slow/fast) appraoch