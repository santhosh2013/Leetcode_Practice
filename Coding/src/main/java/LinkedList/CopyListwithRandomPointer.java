package LinkedList;

import java.util.*;

public class CopyListwithRandomPointer {

    static class Node {
        int val;
        Node next;
        Node random;
        Node(int val) { this.val = val; }
    }

    public static void main(String[] args) {

        Node a = new Node(7);
        Node b = new Node(13);
        Node c = new Node(11);
        a.next = b;
        b.next = c;

        a.random = null;
        b.random = a;
        c.random = b;

        Node copy = copyRandomList(a);

        System.out.println("Cloned list:");
        printList(copy);

        System.out.println("Original unchanged:");
        printList(a);
    }

    public static Node copyRandomList(Node head) {
        if (head == null) return null;

        Map<Node, Node> map = new HashMap<>();

        Node curr = head;
        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        curr = head;
        while (curr != null) {
            map.get(curr).next   = map.get(curr.next);
            map.get(curr).random = map.get(curr.random);
            curr = curr.next;
        }

        return map.get(head);
    }

    static void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            String randomVal = (curr.random != null) ? String.valueOf(curr.random.val) : "null";
            System.out.println("  val=" + curr.val + ", random=" + randomVal);
            curr = curr.next;
        }
    }
}

   //138
  //T.C:O(n)
 //S.C:O(n)
//HashMap (old → new) approach