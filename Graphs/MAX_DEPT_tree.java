import java.util.*;

public class MAX_DEPT_tree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {}

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // Method to calculate maximum depth using BFS
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int d = 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        d++;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                }
            }
            d++;
        }

        return d - 1;
    }

    public static void main(String[] args) {
        MAX_DEPT_tree solver = new MAX_DEPT_tree();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20, new TreeNode(15), new TreeNode(7));

        int depth = solver.maxDepth(root);
        System.out.println("Maximum Depth of the Binary Tree: " + depth);
    }
}
