package HeapAndPriorityQueue;

import java.util.*;

public class KthLargestElementinanArray {

    public static void main(String[] args) {
        int[] nums1 = {3, 2, 1, 5, 6, 4};
        int k1 = 2;
        System.out.println(k1 + "nd largest: " + findKthLargest(nums1, k1));

        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        int k2 = 4;
        System.out.println(k2 + "th largest: " + findKthLargest(nums2, k2));
    }

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
}

    //215
  //T.C:O(n log k)
 //S.C:O(k)
//Min-Heap of Size k approach