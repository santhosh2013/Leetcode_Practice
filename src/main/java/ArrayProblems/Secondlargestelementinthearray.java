package ArrayProblems;

public class Secondlargestelementinthearray {

    public static void main(String[] args) {
        System.out.println("Test 1: " + secondLargest(new int[]{3,1,4,1,5,9,2,6}));
        System.out.println("Test 2: " + secondLargest(new int[]{10,5,8}));
        System.out.println("Test 3: " + secondLargest(new int[]{2,2,3}));
        System.out.println("Test 4: " + secondLargest(new int[]{5,5,3}));
    }

    public static int secondLargest(int[] nums) {
        if (nums.length < 2) {
            throw new IllegalArgumentException("Array needs at least 2 elements");
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : nums) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        return (secondLargest==Integer.MIN_VALUE)?-1:secondLargest;
    }
}


  //T.C:O(n)
 //S.C:O(1)
//Single pass (two trackers) approach