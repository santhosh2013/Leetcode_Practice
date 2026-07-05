package ArrayProblems;

public class NumberofInversions {

    public static void main(String[] args) {
        System.out.println("Test 1: " + numberOfInversions(new int[]{5,3,2,1,4}, 5));
        System.out.println("Test 2: " + numberOfInversions(new int[]{4,3,2,1}, 4));
        System.out.println("Test 3: " + numberOfInversions(new int[]{1,20,6,4,5}, 5));
        System.out.println("Test 4: " + numberOfInversions(new int[]{1,2,3,4,5}, 5));
    }

    public static int numberOfInversions(int[] a, int n) {
        int[] temp = new int[n];
        return (int) mergeSortCount(a, temp, 0, n - 1);
    }

    private static long mergeSortCount(int[] a, int[] temp, int left, int right) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;
        long count = 0;
        count += mergeSortCount(a, temp, left, mid);
        count += mergeSortCount(a, temp, mid + 1, right);
        count += mergeAndCount(a, temp, left, mid, right);
        return count;
    }

    private static long mergeAndCount(int[] a, int[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        long count = 0;
        while (i <= mid && j <= right) {
            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
                count += (mid - i + 1);
            }
        }
        while (i <= mid)   temp[k++] = a[i++];
        while (j <= right) temp[k++] = a[j++];
        for (int x = left; x <= right; x++) a[x] = temp[x];
        return count;
    }
}

  //T.C:O(N log N)
 //S.C:O(N)
//Merge Sort (count during merge) approach