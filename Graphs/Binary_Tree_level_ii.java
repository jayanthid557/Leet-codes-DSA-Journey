import java.util.*;

public class Binary_Tree_level_ii {
    public static class TreeNode {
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

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> l = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if (root == null) {
            return l;
        }

        q.add(root);
        while (!q.isEmpty()) {
            List<Integer> l1 = new ArrayList<>();
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                }
                l1.add(curr.val);
            }
            l.add(l1);
        }

        int size = l.size();
        List<List<Integer>> result = new ArrayList<>();
        for (int i = size - 1; i >= 0; i--) {
            result.add(new ArrayList<>(l.get(i)));
        }

        return result;
    }

    public static void main(String[] args) {
        Binary_Tree_level_ii solution = new Binary_Tree_level_ii();

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20, new TreeNode(15), new TreeNode(7));

        System.out.println(solution.levelOrderBottom(root));
    }
}
