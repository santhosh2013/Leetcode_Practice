package Problems;

import java.util.*;

public class CopyListwithRandomPointer {

    static class Node {
        int val;
        Node next, random;
        Node(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        // [[7,null],[13,0],[11,4],[10,2],[1,0]]
        Node h1 = build(new int[]{7,13,11,10,1},
                new Integer[]{null, 0, 4, 2, 0});
        check("Test 1", h1);

        // [[1,1],[2,1]]
        check("Test 2", build(new int[]{1,2}, new Integer[]{1, 1}));

        // [[3,null],[3,0],[3,null]]
        check("Test 3", build(new int[]{3,3,3}, new Integer[]{null, 0, null}));

        // single node pointing to itself
        check("Test 4", build(new int[]{1}, new Integer[]{0}));

        // empty
        check("Test 5", null);
    }

    // ===== Approach 2: interweaving, O(1) space =====
    static Node copyRandomList(Node head) {
        if (head == null) return null;

        Node cur = head;
        while (cur != null) {                 // step 1: interleave
            Node copy = new Node(cur.val);
            copy.next = cur.next;
            cur.next  = copy;
            cur = copy.next;
        }

        cur = head;
        while (cur != null) {                 // step 2: randoms
            cur.next.random = (cur.random != null) ? cur.random.next : null;
            cur = cur.next.next;
        }

        Node dummy = new Node(0), copyCur = dummy;
        cur = head;
        while (cur != null) {                 // step 3: unzip
            copyCur.next = cur.next;
            copyCur = copyCur.next;
            cur.next = cur.next.next;
            cur = cur.next;
        }
        return dummy.next;
    }

    // ===== Approach 1: HashMap (for comparison) =====
    static Node copyRandomListMap(Node head) {
        if (head == null) return null;
        Map<Node, Node> map = new HashMap<>();
        for (Node c = head; c != null; c = c.next) map.put(c, new Node(c.val));
        for (Node c = head; c != null; c = c.next) {
            map.get(c).next   = map.get(c.next);
            map.get(c).random = map.get(c.random);
        }
        return map.get(head);
    }

    // ===== helpers =====
    /** randomIdx[i] = index of node i's random target, or null. */
    static Node build(int[] vals, Integer[] randomIdx) {
        if (vals.length == 0) return null;
        List<Node> nodes = new ArrayList<>();
        for (int v : vals) nodes.add(new Node(v));
        for (int i = 0; i < vals.length; i++) {
            if (i + 1 < vals.length) nodes.get(i).next = nodes.get(i + 1);
            if (randomIdx[i] != null) nodes.get(i).random = nodes.get(randomIdx[i]);
        }
        return nodes.get(0);
    }

    static void check(String label, Node head) {
        Node copy = copyRandomList(head);
        System.out.println(label);
        System.out.println("  original: " + toStr(head));
        System.out.println("  copy    : " + toStr(copy));
        System.out.println("  deep?   : " + isDeep(head, copy));
        System.out.println("  original intact? " + toStr(head));
    }

    /** verifies no copied node shares an identity with an original node */
    static boolean isDeep(Node orig, Node copy) {
        Set<Node> originals = new HashSet<>();
        for (Node c = orig; c != null; c = c.next) originals.add(c);
        for (Node c = copy; c != null; c = c.next) {
            if (originals.contains(c)) return false;
            if (c.random != null && originals.contains(c.random)) return false;
        }
        return true;
    }

    static String toStr(Node head) {
        Map<Node, Integer> idx = new IdentityHashMap<>();
        int i = 0;
        for (Node c = head; c != null; c = c.next) idx.put(c, i++);

        StringBuilder sb = new StringBuilder("[");
        for (Node c = head; c != null; c = c.next) {
            sb.append("[").append(c.val).append(",")
                    .append(c.random == null ? "null" : idx.get(c.random)).append("]");
            if (c.next != null) sb.append(",");
        }
        return sb.append("]").toString();
    }
}

  //138
 //T.C:O(n) both
//S.C:O(n)[HashMap] / O(1)[Interweaving]