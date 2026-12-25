package Graphs;

import java.util.*;

public class NetworkDelayTime {

    public static void main(String[] args) {
        int[][] times1 = {{2,1,1},{2,3,1},{3,4,1}};
        System.out.println("Test 1: " + networkDelayTime(times1, 4, 2));

        int[][] times2 = {{1,2,1}};
        System.out.println("Test 2: " + networkDelayTime(times2, 2, 2));
    }

    public static int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] time : times) {
            graph.computeIfAbsent(time[0], x -> new ArrayList<>())
                    .add(new int[]{time[1], time[2]});
        }

        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        heap.offer(new int[]{0, k});
        Map<Integer, Integer> dist = new HashMap<>();

        while (!heap.isEmpty()) {
            int[] curr = heap.poll();
            int time = curr[0], node = curr[1];

            if (dist.containsKey(node)) continue;
            dist.put(node, time);

            if (graph.containsKey(node)) {
                for (int[] edge : graph.get(node)) {
                    if (!dist.containsKey(edge[0])) {
                        heap.offer(new int[]{time + edge[1], edge[0]});
                    }
                }
            }
        }

        if (dist.size() != n) return -1;
        int max = 0;
        for (int t : dist.values()) {
            max = Math.max(max, t);
        }
        return max;
    }
}

   //743
  //T.C:O(E log V)
 //S.C:O(V + E)
//Dijkstra's Algorithm approach