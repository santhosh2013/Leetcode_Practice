package HeapAndPriorityQueue;

import java.util.*;

public class LastStoneWeight {

    public static void main(String[] args) {
        int[] stones1 = {2, 7, 4, 1, 8, 1};
        System.out.println("Last stone weight: " + lastStoneWeight(stones1));

        int[] stones2 = {1};
        System.out.println("Last stone weight: " + lastStoneWeight(stones2));

        int[] stones3 = {2, 2};
        System.out.println("Last stone weight: " + lastStoneWeight(stones3));
    }

    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int stone : stones) {
            maxHeap.offer(stone);
        }

        while (maxHeap.size() > 1) {
            int first = maxHeap.poll();
            int second = maxHeap.poll();

            if (first != second) {
                maxHeap.offer(first - second);
            }
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }
}

   //1046
  //T.C:O(n log n)
 //S.C:O(n)
//Max-Heap Simulation approach
