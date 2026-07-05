package Trees;

public class KthSmallestinBST {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    static int count = 0;
    static int result = 0;

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(4);

        int k = 3;
        System.out.println("Inorder (sorted): 1 3 4 5 8");
        System.out.println(k + "rd smallest: " + kthSmallest(root, k));
    }

    public static int kthSmallest(TreeNode root, int k) {
        count = 0;
        result = 0;
        inorder(root, k);
        return result;
    }

    private static void inorder(TreeNode node, int k) {
        if (node == null) return;

        inorder(node.left, k);

        count++;
        if (count == k) {
            result = node.val;
            return;
        }

        inorder(node.right, k);
    }
}

   //230
  //T.C:O(n) worst / O(h+k)
 //S.C:O(h)
//Inorder Traversal approach