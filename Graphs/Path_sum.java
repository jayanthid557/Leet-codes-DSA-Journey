import java.util.*;

public class Path_sum{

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

    public static boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;

        Queue<TreeNode> q = new LinkedList<>();
        Queue<Integer> sumQ = new LinkedList<>();

        q.add(root);
        sumQ.add(root.val);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();
            int currSum = sumQ.poll();

            if (curr.left == null && curr.right == null && currSum == targetSum) {
                return true;
            }

            if (curr.left != null) {
                q.add(curr.left);
                sumQ.add(currSum + curr.left.val);
            }

            if (curr.right != null) {
                q.add(curr.right);
                sumQ.add(currSum + curr.right.val);
            }
        }

        return false;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(4);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);
        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.right = new TreeNode(1);

        int targetSum = 22;
        System.out.println(hasPathSum(root, targetSum));
    }
}
