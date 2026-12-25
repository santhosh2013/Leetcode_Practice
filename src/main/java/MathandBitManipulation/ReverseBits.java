package MathandBitManipulation;

public class ReverseBits {

    public static void main(String[] args) {
        System.out.println("Test 1: " + reverseBits(43261596));
        System.out.println("Test 2: " + reverseBits(1));
        System.out.println("Test 3: " + reverseBits(0));

        System.out.println("Binary check:");
        System.out.println("  in:  " +
                String.format("%32s", Integer.toBinaryString(43261596))
                        .replace(' ', '0'));
        System.out.println("  out: " +
                String.format("%32s", Integer.toBinaryString(964176192))
                        .replace(' ', '0'));
    }

    public static int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result <<= 1;
            result |= (n & 1);
            n >>= 1;
        }
        return result;
    }
}

   //190
  //T.C:O(1)
 //S.C:O(1)
//Shift and Build approach