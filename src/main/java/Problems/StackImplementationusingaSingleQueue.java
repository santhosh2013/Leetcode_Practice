package Problems;

import java.util.LinkedList;
import java.util.Queue;

public class StackImplementationusingaSingleQueue {

    static class StackQ {
        private Queue<Integer> q = new LinkedList<>();

        void push(int x) {
            q.add(x);
            int n = q.size();
            for (int i = 0; i < n - 1; i++) q.add(q.remove());
        }

        int pop() {
            if (q.isEmpty()) { System.out.println("   Stack Underflow"); return -1; }
            return q.remove();
        }

        int top() {
            if (q.isEmpty()) { System.out.println("   Stack is empty"); return -1; }
            return q.peek();
        }

        int size()        { return q.size(); }
        boolean isEmpty() { return q.isEmpty(); }

        void print() {
            System.out.println("   [top -> bottom]: " + q + "  (size=" + q.size() + ")");
        }
    }

    public static void main(String[] args) {
        StackQ st = new StackQ();

        System.out.println("-- initial state --");
        System.out.println("   isEmpty=" + st.isEmpty() + ", size=" + st.size());
        st.pop();
        st.top();

        System.out.println("\n-- push 10, 20, 30 --");
        st.push(10); st.print();
        st.push(20); st.print();
        st.push(30); st.print();
        System.out.println("   top=" + st.top() + "   <- newest, LIFO ");

        System.out.println("\n-- pop twice --");
        System.out.println("   popped " + st.pop());
        System.out.println("   popped " + st.pop());
        st.print();

        System.out.println("\n-- interleaved push/pop --");
        st.push(40); st.print();
        st.push(50); st.print();
        System.out.println("   popped " + st.pop());
        st.print();

        System.out.println("\n-- drain completely --");
        while (!st.isEmpty()) System.out.println("   popped " + st.pop());
        System.out.println("   isEmpty=" + st.isEmpty());
        st.pop();

        System.out.println("\n-- LIFO verification: push 1..5, pop all --");
        for (int i = 1; i <= 5; i++) st.push(i);
        st.print();
        StringBuilder order = new StringBuilder();
        while (!st.isEmpty()) order.append(st.pop()).append(" ");
        System.out.println("   pop order: " + order.toString().trim() + "   (expected 5 4 3 2 1)");
    }
}

  //O(1) for every operation, Except for push[O(n)]
 //S.C:O(1) For Every Operation[Overall: O(n) for array]
//Stack Implementation using a Single Queue