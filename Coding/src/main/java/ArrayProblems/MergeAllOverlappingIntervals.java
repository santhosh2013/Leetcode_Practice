package ArrayProblems;

import java.util.*;

public class MergeAllOverlappingIntervals {

    public static void main(String[] args) {
        int[][] test1 = {{1,2},{1,3},{1,6},{3,4},{4,4},{4,5},{5,5},{6,6},{6,6}};
        System.out.println("Test 1: " + mergeIntervals(test1));

        int[][] test2 = {{2,2},{2,3},{2,5},{3,6},{4,4},{4,5},{6,6}};
        System.out.println("Test 2: " + mergeIntervals(test2));

        int[][] test3 = {{1,3},{2,4},{3,5},{6,7}};
        System.out.println("Test 3: " + mergeIntervals(test3));

        int[][] test4 = {{1,4},{4,5}};
        System.out.println("Test 4: " + mergeIntervals(test4));
    }

    public static List<List<Integer>> mergeIntervals(int[][] arr) {
        Arrays.sort(arr, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
        List<List<Integer>> merged = new ArrayList<>();

        for (int[] interval : arr) {
            if (merged.isEmpty() || interval[0] > merged.get(merged.size() - 1).get(1)) {
                merged.add(new ArrayList<>(Arrays.asList(interval[0], interval[1])));
            } else {
                List<Integer> last = merged.get(merged.size() - 1);
                last.set(1, Math.max(last.get(1), interval[1]));
            }
        }
        return merged;
    }
}

  //T.C:O(n log n)
 //S.C:O(n)
//Sort + Linear Sweep approach