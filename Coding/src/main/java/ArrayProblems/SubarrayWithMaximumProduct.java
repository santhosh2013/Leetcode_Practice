package ArrayProblems;

public class SubarrayWithMaximumProduct {

    public static void main(String[] args) {
        System.out.println("Test 1: " + subarrayWithMaxProduct(new int[]{1,-2,3,-4}));
        System.out.println("Test 2: " + subarrayWithMaxProduct(new int[]{-1,3,0,-4,3}));
        System.out.println("Test 3: " + subarrayWithMaxProduct(new int[]{-2,3,-4}));
        System.out.println("Test 4: " + subarrayWithMaxProduct(new int[]{2,3,-2,4}));
        System.out.println("Test 5: " + subarrayWithMaxProduct(new int[]{-2,0,-1}));
    }

    public static int subarrayWithMaxProduct(int[] arr) {
        int n = arr.length;
        int maxEndingHere = arr[0], minEndingHere = arr[0], result = arr[0];

        for (int i = 1; i < n; i++) {
            int curr = arr[i];
            if (curr < 0) {
                int temp = maxEndingHere;
                maxEndingHere = minEndingHere;
                minEndingHere = temp;
            }
            maxEndingHere = Math.max(curr, maxEndingHere * curr);
            minEndingHere = Math.min(curr, minEndingHere * curr);
            result = Math.max(result, maxEndingHere);
        }
        return result;
    }
}

  //T.C:O(n)
 //S.C:O(1)
//Track Max & Min (modified Kadane) approach