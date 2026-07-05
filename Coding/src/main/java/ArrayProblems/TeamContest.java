package ArrayProblems;

public class TeamContest {

    public static void main(String[] args) {
        System.out.println("Test 1: " + team(new int[]{4,1,2,3,1}, 5));
        System.out.println("Test 2: " + team(new int[]{100,49,201,100}, 4));
        System.out.println("Test 3: " + team(new int[]{1,2,3,4,5}, 5));
    }

    public static int team(int[] skill, int n) {
        int[] temp = new int[n];
        return (int) mergeSortCount(skill, temp, 0, n - 1);
    }

    private static long mergeSortCount(int[] a, int[] temp, int left, int right) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;
        long count = 0;
        count += mergeSortCount(a, temp, left, mid);
        count += mergeSortCount(a, temp, mid + 1, right);
        count += countPairs(a, left, mid, right);
        merge(a, temp, left, mid, right);
        return count;
    }

    private static long countPairs(int[] a, int left, int mid, int right) {
        long count = 0;
        int j = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (j <= right && (long) a[i] > 2L * a[j]) j++;
            count += (j - (mid + 1));
        }
        return count;
    }

    private static void merge(int[] a, int[] temp, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (a[i] <= a[j]) temp[k++] = a[i++];
            else              temp[k++] = a[j++];
        }
        while (i <= mid)   temp[k++] = a[i++];
        while (j <= right) temp[k++] = a[j++];
        for (int x = left; x <= right; x++) a[x] = temp[x];
    }
}

  //T.C:O(N log N)
 //S.C:O(N)
//Merge Sort (separate count pass) approach