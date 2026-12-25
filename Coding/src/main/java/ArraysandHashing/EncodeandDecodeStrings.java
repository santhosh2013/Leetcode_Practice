package ArraysandHashing;

import java.util.*;

public class EncodeandDecodeStrings {

    public static void main(String[] args) {
        List<String> input = Arrays.asList("hello", "world", "#weird", "");

        String encoded = encode(input);
        System.out.println("Encoded: " + encoded);

        List<String> decoded = decode(encoded);
        System.out.println("Decoded: " + decoded);
    }

    public static String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    public static List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < s.length()) {
            int j = i;
            while (s.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(s.substring(i, j));

            String str = s.substring(j + 1, j + 1 + length);
            result.add(str);

            i = j + 1 + length;
        }

        return result;
    }
}

   //271
  //T.C:O(n)
 //S.C:O(n)
//Length-Prefix Encoding (len#string) approach