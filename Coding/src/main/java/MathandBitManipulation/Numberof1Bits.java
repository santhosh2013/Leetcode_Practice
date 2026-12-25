package MathandBitManipulation;

public class Numberof1Bits {

    public static void main(String[] args) {
        System.out.println("Test 1: " + hammingWeight(11));
        System.out.println("Test 2: " + hammingWeight(128));
        System.out.println("Test 3: " + hammingWeight(255));
        System.out.println("Test 4: " + hammingWeight(0));
    }

    public static int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }
}

   //191
  //T.C:O(1)
 //S.C:O(1)
//Brian Kernighan's Algorithm approach