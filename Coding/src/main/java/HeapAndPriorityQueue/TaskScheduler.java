package HeapAndPriorityQueue;

import java.util.*;

public class TaskScheduler {

    public static void main(String[] args) {
        char[] tasks1 = {'A', 'A', 'A', 'B', 'B', 'B'};
        System.out.println("Least intervals: " + leastInterval(tasks1, 2));

        char[] tasks2 = {'A', 'A', 'A', 'B', 'B', 'B'};
        System.out.println("Least intervals: " + leastInterval(tasks2, 0));

        char[] tasks3 = {'A', 'A', 'A', 'A', 'A', 'A', 'B', 'C', 'D', 'E', 'F', 'G'};
        System.out.println("Least intervals: " + leastInterval(tasks3, 2));
    }

    public static int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char task : tasks) {
            freq[task - 'A']++;
        }

        int maxFreq = 0;
        for (int f : freq) {
            maxFreq = Math.max(maxFreq, f);
        }

        int maxCount = 0;
        for (int f : freq) {
            if (f == maxFreq) {
                maxCount++;
            }
        }

        int intervals = (maxFreq - 1) * (n + 1) + maxCount;
        return Math.max(intervals, tasks.length);
    }
}

   //621
  //T.C:O(n)
 //S.C:O(1)
//Greedy Math Formula approach