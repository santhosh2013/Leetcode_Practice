package Problems;

import java.util.ArrayDeque;
import java.util.Deque;

public class QueueImplementationusingStack {

    static class MyQueue {
        private Deque<Integer> s1 = new ArrayDeque<>();   // in
        private Deque<Integer> s2 = new ArrayDeque<>();   // out

        void push(int x) { s1.push(x); }

        int pop() {
            if (isEmpty()) { System.out.println("   Queue Underflow"); return -1; }
            transferIfNeeded();
            return s2.pop();
        }

        int peek() {
            if (isEmpty()) { System.out.println("   Queue is empty"); return -1; }
            transferIfNeeded();
            return s2.peek();
        }

        private void transferIfNeeded() {
            if (s2.isEmpty()) while (!s1.isEmpty()) s2.push(s1.pop());
        }

        int size()        { return s1.size() + s2.size(); }
        boolean isEmpty() { return s1.isEmpty() && s2.isEmpty(); }

        void print() {
            System.out.println("   s1(in)=" + s1 + "  s2(out)=" + s2
                    + "  size=" + size());
        }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue();

        System.out.println("-- initial state --");
        System.out.println("   isEmpty=" + q.isEmpty() + ", size=" + q.size());
        q.pop();
        q.peek();

        System.out.println("\n-- push 1,2,3 --");
        q.push(1); q.push(2); q.push(3);
        q.print();
        System.out.println("   peek=" + q.peek() + "   <- oldest, FIFO ");
        q.print();

        System.out.println("\n-- pop once --");
        System.out.println("   popped " + q.pop());
        q.print();

        System.out.println("\n-- push 4 while s2 still has elements --");
        q.push(4);
        q.print();
        System.out.println("   popped " + q.pop() + "   (no transfer needed)");
        System.out.println("   popped " + q.pop());
        q.print();
        System.out.println("   popped " + q.pop() + "   (transfer happened here)");
        q.print();

        System.out.println("\n-- underflow --");
        q.pop();

        System.out.println("\n-- FIFO verification: push 1..5, pop all --");
        for (int i = 1; i <= 5; i++) q.push(i);
        StringBuilder order = new StringBuilder();
        while (!q.isEmpty()) order.append(q.pop()).append(" ");
        System.out.println("   pop order: " + order.toString().trim()
                + "   (expected 1 2 3 4 5)");

        System.out.println("\n-- interleaved stress test --");
        MyQueue r = new MyQueue();
        r.push(1); r.push(2);
        System.out.println("   popped " + r.pop());   // 1
        r.push(3);
        System.out.println("   popped " + r.pop());   // 2
        r.push(4); r.push(5);
        System.out.println("   popped " + r.pop());   // 3
        System.out.println("   popped " + r.pop());   // 4
        System.out.println("   popped " + r.pop());   // 5
    }
}

  //O(1)[push], O(1)[pop](amortised)
 //S.C:O(n)
//Queue Implementation using Stack