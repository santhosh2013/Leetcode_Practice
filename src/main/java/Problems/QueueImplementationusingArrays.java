package Problems;

public class QueueImplementationusingArrays {

    static class Queue {
        private int[] arr;
        private int front, rear, size, capacity;

        Queue(int capacity) {
            this.capacity = capacity;
            this.arr = new int[capacity];
            this.front = 0;
            this.rear = -1;
            this.size = 0;
        }

        void push(int x) {
            if (isFull()) { System.out.println("   Queue Overflow (cannot push " + x + ")"); return; }
            rear = (rear + 1) % capacity;
            arr[rear] = x;
            size++;
        }

        int pop() {
            if (isEmpty()) { System.out.println("   Queue Underflow"); return -1; }
            int val = arr[front];
            front = (front + 1) % capacity;
            size--;
            return val;
        }

        int peek() {
            if (isEmpty()) { System.out.println("   Queue is empty"); return -1; }
            return arr[front];
        }

        int size()        { return size; }
        boolean isEmpty() { return size == 0; }
        boolean isFull()  { return size == capacity; }

        void print() {
            System.out.print("   [front -> rear]: ");
            for (int i = 0; i < size; i++) System.out.print(arr[(front + i) % capacity] + " ");
            System.out.println("  (size=" + size + ", front=" + front + ", rear=" + rear + ")");
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);

        System.out.println("-- initial state --");
        System.out.println("   isEmpty=" + q.isEmpty() + ", size=" + q.size());
        q.pop();                                   // underflow
        q.peek();                                  // empty peek

        System.out.println("\n-- enqueue 10,20,30 --");
        q.push(10); q.push(20); q.push(30);
        q.print();
        System.out.println("   peek=" + q.peek() + "   (FIFO: oldest first)");

        System.out.println("\n-- dequeue twice --");
        System.out.println("   popped " + q.pop());
        System.out.println("   popped " + q.pop());
        q.print();

        System.out.println("\n-- enqueue 40,50,60,70 (forces WRAP) --");
        q.push(40); q.push(50); q.push(60); q.push(70);
        q.print();
        System.out.println("   isFull=" + q.isFull() + "   <- rear wrapped past index 0 ");
        q.push(80);                                // overflow

        System.out.println("\n-- draining completely --");
        while (!q.isEmpty()) System.out.println("   popped " + q.pop());
        System.out.println("   isEmpty=" + q.isEmpty() + ", size=" + q.size());
        q.pop();                                   // underflow again

        System.out.println("\n-- reuse after full drain (naive version fails here) --");
        q.push(99); q.push(100);
        q.print();
    }
}

  //O(1) For Every Operation
 //S.C:O(1) For Every Operation[Overall: O(n) for array]
//Implementation of Queue using Arrays