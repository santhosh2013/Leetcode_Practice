package Problems;

public class SumofTwoIntegers {
    static class Solution {
        public int getSum(int a, int b) {
            while (b != 0) {
                int carry = (a & b) << 1;
                a = a ^ b;
                b = carry;
            }
            return a;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.getSum(1, 2));    
        System.out.println(sol.getSum(3, 5));    
        System.out.println(sol.getSum(-2, 3));   
        System.out.println(sol.getSum(-5, -7)); 
        System.out.println(sol.getSum(0, 0));   
    }
}

   //371
  //T.C:O(1)
 //S.C:O(1)
//Bit Manipulation (XOR for sum + AND/shift for carry) approach