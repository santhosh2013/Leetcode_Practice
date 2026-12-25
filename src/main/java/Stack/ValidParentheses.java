package Stack;

import java.util.*;

public class ValidParentheses {

    public static void main(String[] args) {
        System.out.println(isValid("([{}])"));
        System.out.println(isValid("(]"));
        System.out.println(isValid(")"));
        System.out.println(isValid("(("));
        System.out.println(isValid("()[]{}"));
    }

    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;

                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }

        return stack.isEmpty();
    }
}

   //20
  //T.C:O(n)
 //S.C:O(n)
//Stack (push opens, match on close) approach