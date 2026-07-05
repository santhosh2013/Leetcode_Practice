package Trees;

public class ValidateBST {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public static void main(String[] args) {
        TreeNode valid = new TreeNode(5);
        valid.left = new TreeNode(3);
        valid.right = new TreeNode(8);
        valid.left.left = new TreeNode(1);
        valid.left.right = new TreeNode(4);

        System.out.println("Valid tree? " + isValidBST(valid));
        TreeNode invalid = new TreeNode(5);
        invalid.left = new TreeNode(1);
        invalid.right = new TreeNode(6);
        invalid.right.left = new TreeNode(3);
        invalid.right.right = new TreeNode(7);

        System.out.println("Valid tree? " + isValidBST(invalid));
    }

    public static boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true;

        if (node.val <= min || node.val >= max) return false;

        return validate(node.left, min, node.val)
                && validate(node.right, node.val, max);
    }
}

   //98
  //T.C:O(n)
 //S.C:O(h)
//DFS with Min/Max Bounds approach