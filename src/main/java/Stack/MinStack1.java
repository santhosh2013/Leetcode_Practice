package Stack;

import java.util.*;

public class MinStack1 {

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(8);
        minStack.push(5);
        minStack.push(0);
        minStack.push(2);

        System.out.println(minStack.getMin());
        System.out.println(minStack.top());
        minStack.pop();
        System.out.println(minStack.top());
        System.out.println(minStack.getMin());
    }

    static class MinStack {
        private Deque<Integer> stack;
        private Deque<Integer> minStack;

        public MinStack() {
            stack = new ArrayDeque<>();
            minStack = new ArrayDeque<>();
        }

        public void push(int val) {
            stack.push(val);
            if (minStack.isEmpty()) {
                minStack.push(val);
            } else {
                minStack.push(Math.min(val, minStack.peek()));
            }
        }

        public void pop() {
            stack.pop();
            minStack.pop();
        }

        public int top() {
            return stack.peek();
        }

        public int getMin() {
            return minStack.peek();
        }
    }
}

   //155
  //T.C:O(1)
 //S.C:O(n)
//Two Stacks (value + running min) approach