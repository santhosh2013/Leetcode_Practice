package Problems;

public class FlatteningaLinkedList {

    static class Node {
        int data;
        Node next, bottom;
        Node(int d) { data = d; }
    }
    //Main
    static class GFG {
        Node mergeTwoLists(Node a, Node b) {
            Node temp = new Node(0);
            Node res = temp;

            while (a != null && b != null) {
                if (a.data < b.data) {
                    temp.bottom = a;
                    temp = temp.bottom;
                    a = a.bottom;
                } else {
                    temp.bottom = b;
                    temp = temp.bottom;
                    b = b.bottom;
                }
                temp.next = null;
            }
            if (a != null) temp.bottom = a;
            else temp.bottom = b;
            return res.bottom;
        }

        Node flatten(Node root) {
            if (root == null || root.next == null) return root;
            root.next = flatten(root.next);
            root = mergeTwoLists(root, root.next);
            return root;
        }
    }

    // ---------- helpers ----------
    /** builds one vertical (bottom) list */
    static Node buildCol(int... vals) {
        Node dummy = new Node(0), tail = dummy;
        for (int v : vals) { tail.bottom = new Node(v); tail = tail.bottom; }
        return dummy.bottom;
    }

    /** links column heads horizontally via next */
    static Node link(Node... cols) {
        for (int i = 0; i < cols.length - 1; i++) cols[i].next = cols[i + 1];
        return cols[0];
    }

    static String toStr(Node head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.data);
            if (head.bottom != null) sb.append(" -> ");
            head = head.bottom;
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        GFG sol = new GFG();

        Node t1 = link(
                buildCol(5, 7, 8, 30),
                buildCol(10, 20),
                buildCol(19, 22, 50),
                buildCol(28, 35, 40, 45)
        );
        System.out.println("T1: " + toStr(sol.flatten(t1)));

        Node t2 = link(buildCol(1, 2, 3));
        System.out.println("T2: " + toStr(sol.flatten(t2)));

        Node t3 = link(buildCol(3), buildCol(1), buildCol(2));
        System.out.println("T3: " + toStr(sol.flatten(t3)));

        Node t4 = link(buildCol(1, 1), buildCol(1), buildCol(1, 1));
        System.out.println("T4: " + toStr(sol.flatten(t4)));

        System.out.println("T5: " + toStr(sol.flatten(null)));
    }
}

  //T.C:O(N×k)
 //S.C:O(k) recursion stack
//Recursive Right-to-Left Merging of Sorted Lists (Merge-Two-Sorted-Lists applied repeatedly) approach