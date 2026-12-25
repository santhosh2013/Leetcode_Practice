package ArrayProblems;

public class LargestElementintheArray {

    public static void main(String[] args) {
        System.out.println("Test 1: " + largest(new int[]{3,1,4,1,5,9,2,6}));
        System.out.println("Test 2: " + largest(new int[]{10,5,8}));
        System.out.println("Test 3: " + largest(new int[]{-3,-1,-7}));
        System.out.println("Test 4: " + largest(new int[]{42}));
    }

    public static int largest(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }
}

//Single Pass (Running Max) approach
//T.C:O(n)
//S.C:O(1)