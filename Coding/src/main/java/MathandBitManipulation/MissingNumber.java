package MathandBitManipulation;

public class MissingNumber {

    public static void main(String[] args) {
        System.out.println("XOR approach:");
        System.out.println("Test 1: " + missingNumberXOR(new int[]{3,0,1}));
        System.out.println("Test 2: " + missingNumberXOR(new int[]{0,1}));
        System.out.println("Test 3: " + missingNumberXOR(
                new int[]{9,6,4,2,3,5,7,0,1}));

        System.out.println("\nSum formula approach:");
//        System.out.println("Test 1: " + missingNumberSum(new int[]{3,0,1}));
//        System.out.println("Test 2: " + missingNumberSum(new int[]{0,1}));
//        System.out.println("Test 3: " + missingNumberSum(
//                new int[]{9,6,4,2,3,5,7,0,1}));
    }

    public static int missingNumberXOR(int[] nums) {
        int result = nums.length;
        for (int i = 0; i < nums.length; i++) {
            result ^= i ^ nums[i];
        }
        return result;
    }

//    public static int missingNumberSum(int[] nums) {
//        int n = nums.length;
//        int expectedSum = n * (n + 1) / 2;
//        int actualSum = 0;
//        for (int num : nums) {
//            actualSum += num;
//        }
//        return expectedSum - actualSum;
//    }
}

   //268
  //T.C:O(n)
 //S.C:O(1)
//XOR (or Sum Formula) approach