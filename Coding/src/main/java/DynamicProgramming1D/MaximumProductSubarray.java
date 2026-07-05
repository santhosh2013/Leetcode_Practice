package DynamicProgramming1D;

public class MaximumProductSubarray {

    public static void main(String[] args) {
        System.out.println("Test 1: " + maxProduct(new int[]{2,3,-2,4}));
        System.out.println("Test 2: " + maxProduct(new int[]{-2,0,-1}));
        System.out.println("Test 3: " + maxProduct(new int[]{-2,3,-4}));
        System.out.println("Test 4: " + maxProduct(new int[]{-2}));
    }

    public static int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int minProd = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            if (num < 0) {
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }

            maxProd = Math.max(num, maxProd * num);
            minProd = Math.min(num, minProd * num);

            result = Math.max(result, maxProd);
        }

        return result;
    }
}

   //152
  //T.C:O(n)
 //S.C:O(1)
//Track Max & Min (DP) approach