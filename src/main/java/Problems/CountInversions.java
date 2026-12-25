package Problems;

import java.util.Arrays;

public class CountInversions {

    public int inversionCount(int arr[]) {
        int n = arr.length;
        int[] temp = new int[n];
        return (int) mergeSort(arr, temp, 0, n - 1);
    }

    private long mergeSort(int[] arr, int[] temp, int left, int right) {
        long inv = 0;
        if (right > left) {
            int mid = left + (right - left) / 2;
            inv += mergeSort(arr, temp, left, mid);
            inv += mergeSort(arr, temp, mid + 1, right);
            inv += merge(arr, temp, left, mid + 1, right);
        }
        return inv;
    }

    private long merge(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left, j = mid, k = left;
        long inv = 0;
        while (i <= mid - 1 && j <= right) {
            if (arr[i] <= arr[j]) temp[k++] = arr[i++];
            else {
                temp[k++] = arr[j++];
                inv += (mid - i);
            }
        }
        while (i <= mid - 1) temp[k++] = arr[i++];
        while (j <= right)   temp[k++] = arr[j++];
        for (i = left; i <= right; i++) arr[i] = temp[i];
        return inv;
    }

    public static void main(String[] args) {
        CountInversions sol = new CountInversions();

        int[][] tests = {
                {5, 3, 2, 4, 1},
                {2, 4, 1, 3, 5},
                {2, 3, 4, 5, 6},
                {10, 10, 10},
                {5, 4, 3, 2, 1},
                {1},
                {2, 1}
        };

        for (int[] t : tests) {
            int[] copy = t.clone();
            System.out.printf("%-18s -> %d%n",
                    Arrays.toString(t), sol.inversionCount(copy));
        }
    }
}

  //T.C:O(n log n)
 //S.C:O(n) temp array + O(log n) recursive stack
//Modified Merge Sort (Divide & Conquer) approach