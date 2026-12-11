import java.util.*;

public class Sum_of_left_leaves {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static int sumOfLeftLeaves(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int sum = 0;

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            if (curr.left != null) {
                if (curr.left.left == null && curr.left.right == null) {
                    sum += curr.left.val;
                } else {
                    q.add(curr.left);
                }
            }

            if (curr.right != null) {
                q.add(curr.right);
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        TreeNode root1 = new TreeNode(3);
        root1.left = new TreeNode(9);
        root1.right = new TreeNode(20, new TreeNode(15), new TreeNode(7));

        System.out.println("Output 1 (Expected: 24): " + sumOfLeftLeaves(root1));
        TreeNode root2 = new TreeNode(1);

        System.out.println("Output 2 (Expected: 0): " + sumOfLeftLeaves(root2));
    }
}
