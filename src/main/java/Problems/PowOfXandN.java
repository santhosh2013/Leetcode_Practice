package Problems;

public class PowOfXandN {

    public static void main(String[] args) {
        System.out.println("Test 1: " + myPow(2.00000, 10));
        System.out.println("Test 2: " + myPow(2.10000, 3));
        System.out.println("Test 3: " + myPow(2.00000, -2));
        System.out.println("Test 4: " + myPow(1.00000, 2147483647));
        System.out.println("Test 5: " + myPow(2.00000, -2147483648));
        System.out.println("Test 6: " + myPow(5.0, 0));
        System.out.println("Test 7: " + myPow(0.00001, 2147483647));
    }

    static double myPow(double x, int n) {
        double ans=1.0;
        long nn=n;
        if(nn<0) nn=-1*nn;
        while(nn>0){
            if(nn%2==1){
                ans=ans*x;
                nn=nn-1;
            }
            else{
                x=x*x;
                nn=nn/2;
            }
        }
        if(n<0) ans=(double)(1.0)/(double)(ans);
        return ans;
    }
}

   //50
  //T.C:O(log n)
 //S.C:O(1)
//Binary Exponentiation (subtract-and-square variant) approach