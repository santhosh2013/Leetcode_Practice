package LinkedList;

public class LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(3);
        ListNode second = new ListNode(2);
        ListNode third = new ListNode(0);
        ListNode fourth = new ListNode(-4);

        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = second;

        System.out.println(hasCycle(head));

        ListNode noCycle = new ListNode(1);
        noCycle.next = new ListNode(2);
        noCycle.next.next = new ListNode(3);

        System.out.println(hasCycle(noCycle));
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}

   //141
  //T.C:O(n)
 //S.C:O(1)
//Floyd's Cycle Detection (slow/fast pointers) approach