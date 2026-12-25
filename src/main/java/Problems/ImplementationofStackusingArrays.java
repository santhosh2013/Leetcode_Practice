package Problems;

public class ImplementationofStackusingArrays {

    static class Stack {
        private int[] arr;
        private int top;
        private int capacity;

        Stack(int capacity) {
            this.capacity = capacity;
            this.arr = new int[capacity];
            this.top = -1;
        }

        void push(int x) {
            if (isFull()) { System.out.println("   Stack Overflow (cannot push " + x + ")"); return; }
            arr[++top] = x;
        }

        int pop() {
            if (isEmpty()) { System.out.println("   Stack Underflow"); return -1; }
            return arr[top--];
        }

        int peek() {
            if (isEmpty()) { System.out.println("   Stack is empty"); return -1; }
            return arr[top];
        }

        int size()        { return top + 1; }
        boolean isEmpty() { return top == -1; }
        boolean isFull()  { return top == capacity - 1; }

        void print() {
            System.out.print("   [bottom -> top]: ");
            for (int i = 0; i <= top; i++) System.out.print(arr[i] + " ");
            System.out.println("   (size=" + size() + ", top=" + top + ")");
        }
    }

    public static void main(String[] args) {
        Stack st = new Stack(5);

        System.out.println("-- initial state --");
        System.out.println("   isEmpty=" + st.isEmpty() + ", size=" + st.size());
        st.pop();                                  // underflow
        st.peek();                                 // empty peek

        System.out.println("\n-- pushing 10,20,30 --");
        st.push(10); st.push(20); st.push(30);
        st.print();
        System.out.println("   peek=" + st.peek());

        System.out.println("\n-- popping twice --");
        System.out.println("   popped " + st.pop());
        System.out.println("   popped " + st.pop());
        st.print();

        System.out.println("\n-- filling to capacity --");
        st.push(40); st.push(50); st.push(60); st.push(70);
        st.print();
        System.out.println("   isFull=" + st.isFull());
        st.push(80);                               // overflow

        System.out.println("\n-- draining completely --");
        while (!st.isEmpty()) System.out.println("   popped " + st.pop());
        System.out.println("   isEmpty=" + st.isEmpty() + ", size=" + st.size());
        st.pop();                                  // underflow again
    }
}

  //O(1) For Every Operation
 //S.C:O(1) For Every Operation[Overall: O(n) for array]
//Implementation of Stack using Arrays