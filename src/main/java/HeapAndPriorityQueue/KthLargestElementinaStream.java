package HeapAndPriorityQueue;

import java.util.*;

public class KthLargestElementinaStream {

    public static void main(String[] args) {
        KthLargest kth = new KthLargest(3, new int[]{4, 5, 8, 2});

        System.out.println("add(3):  " + kth.add(3));
        System.out.println("add(5):  " + kth.add(5));
        System.out.println("add(10): " + kth.add(10));
        System.out.println("add(9):  " + kth.add(9));
        System.out.println("add(4):  " + kth.add(4));
    }

    static class KthLargest {

        private PriorityQueue<Integer> minHeap;
        private int k;

        public KthLargest(int k, int[] nums) {
            this.k = k;
            this.minHeap = new PriorityQueue<>();
            for (int num : nums) {
                add(num);
            }
        }

        public int add(int val) {
            minHeap.offer(val);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
            return minHeap.peek();
        }
    }
}

   //703
  //T.C:O(n log k) init, O(log k) per add
 //S.C:O(k)
//Min-Heap of Size k approach