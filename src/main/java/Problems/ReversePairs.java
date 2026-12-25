package Problems;

import java.util.*;

public class ReversePairs {
    static class Solution {
        int merge(int[] nums, int low, int mid, int high) {
            int c = 0, j = mid + 1;
            for (int i = low; i <= mid; i++) {
                while (j <= high && nums[i] > (2 * (long) nums[j])) j++;
                c += (j - (mid + 1));
            }
            ArrayList<Integer> temp = new ArrayList<>();
            int left = low, right = mid + 1;
            while (left <= mid && right <= high) {
                if (nums[left] <= nums[right]) temp.add(nums[left++]);
                else temp.add(nums[right++]);
            }
            while (left <= mid) temp.add(nums[left++]);
            while (right <= high) temp.add(nums[right++]);
            for (int i = low; i <= high; i++) nums[i] = temp.get(i - low);
            return c;
        }

        int mergeSort(int[] nums, int low, int high) {
            if (low >= high) return 0;
            int mid = (low + high) / 2;
            int inv = mergeSort(nums, low, mid);
            inv += mergeSort(nums, mid + 1, high);
            inv += merge(nums, low, mid, high);
            return inv;
        }

        public int reversePairs(int[] nums) {
            return mergeSort(nums, 0, nums.length - 1);
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.reversePairs(new int[]{2, 4, 3, 5, 1}));
        System.out.println(sol.reversePairs(new int[]{1, 3, 2, 3, 1}));
        System.out.println(sol.reversePairs(new int[]{2147483647, 2147483647, 2147483647, 2147483647, 2147483647, -2147483647}));
    }
}

   //493
  //T.C: O(n log n)
 //S.C: O(n)
//Merge Sort (Modified – count during merge) approach