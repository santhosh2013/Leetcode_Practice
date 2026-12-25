package HeapAndPriorityQueue;

import java.util.*;

public class FindMedianfromDataStream {

    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();

        mf.addNum(1);
        System.out.println("Median: " + mf.findMedian());

        mf.addNum(2);
        System.out.println("Median: " + mf.findMedian());

        mf.addNum(3);
        System.out.println("Median: " + mf.findMedian());

        mf.addNum(4);
        System.out.println("Median: " + mf.findMedian());

        mf.addNum(5);
        System.out.println("Median: " + mf.findMedian());
    }

    static class MedianFinder {

        private PriorityQueue<Integer> maxHeap;
        private PriorityQueue<Integer> minHeap;

        public MedianFinder() {
            maxHeap = new PriorityQueue<>(Collections.reverseOrder());
            minHeap = new PriorityQueue<>();
        }

        public void addNum(int num) {
            maxHeap.offer(num);
            minHeap.offer(maxHeap.poll());
            if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }
        }

        public double findMedian() {
            if (maxHeap.size() > minHeap.size()) {
                return maxHeap.peek();
            }
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        }
    }
}

   //295
  //T.C:O(log n) add, O(1) median
 //S.C:O(n)
//Two Heaps (Max-Heap + Min-Heap) approach