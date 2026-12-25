package ArrayProblems;

public class CheckSortedArray {

    public static void main(String[] args) {
        System.out.println("Test 1: " + isSorted(new int[]{1,2,3,4,5}));
        System.out.println("Test 2: " + isSorted(new int[]{1,3,2,4}));
        System.out.println("Test 3: " + isSorted(new int[]{5}));
        System.out.println("Test 4: " + isSorted(new int[]{2,2,3}));
        System.out.println("Test 5: " + isSorted(new int[]{}));
        System.out.println("Test 6: " + isSorted(new int[]{5,4,3,2,1}));
    }

    public static int isSorted(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < nums[i - 1]) {
                return 0;
            }
        }
        return 1;
    }
}


  //T.C:O(n)
 //S.C:O(1)
//Single Pass (Adjacent Comparison) approach