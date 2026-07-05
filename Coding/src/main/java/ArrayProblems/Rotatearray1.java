package ArrayProblems;
import java.util.ArrayList;
import java.util.Arrays;

public class Rotatearray1 {

    public static void reverse(ArrayList<Integer> arr, int l, int r) {
        while (l < r) {
            int t = arr.get(l);
            arr.set(l, arr.get(r));
            arr.set(r, t);
            l++;
            r--;
        }
    }

    public static ArrayList<Integer> rotateArray(ArrayList<Integer> arr, int k) {
        int n = arr.size();
        if (n == 0) {
            return arr;
        }
        k = k % n;
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
        return arr;
    }

    public static void main(String[] args) {
        ArrayList<Integer> a1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println("Test 1: " + rotateArray(a1, 2));

        ArrayList<Integer> a2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7));
        System.out.println("Test 2: " + rotateArray(a2, 3));

        ArrayList<Integer> a3 = new ArrayList<>(Arrays.asList(1, 2));
        System.out.println("Test 3: " + rotateArray(a3, 3));

        ArrayList<Integer> a4 = new ArrayList<>(Arrays.asList(7));
        System.out.println("Test 4: " + rotateArray(a4, 5));

        ArrayList<Integer> a5 = new ArrayList<>();
        System.out.println("Test 5: " + rotateArray(a5, 3));
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Reversal Algorithm approach