package Trees;

public class LowestCommonAncestorofaBinarySearchTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);
        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);

        TreeNode p = root.left;
        TreeNode q = root.right;
        System.out.println("LCA(2, 8) = " + lowestCommonAncestor(root, p, q).val);

        p = root.left;
        q = root.left.right;
        System.out.println("LCA(2, 4) = " + lowestCommonAncestor(root, p, q).val);

        p = root.left.right.left;
        q = root.left.right.right;
        System.out.println("LCA(3, 5) = " + lowestCommonAncestor(root, p, q).val);
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root;

        while (curr != null) {
            if (p.val < curr.val && q.val < curr.val) {
                curr = curr.left;
            } else if (p.val > curr.val && q.val > curr.val) {
                curr = curr.right;
            } else {
                return curr;
            }
        }

        return null;
    }
}

   //235
  //T.C:O(h)
 //S.C:O(1)
//BST Property Navigation (Iterative) approach