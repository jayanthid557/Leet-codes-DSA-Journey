import java.util.*;

class Tree_zigzag_traverse{
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> l = new ArrayList<>();
        if (root == null) return l;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int idx = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> l1 = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                l1.add(curr.val);

                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }

            if (idx % 2 != 0) {
                Collections.reverse(l1);
            }
            idx++;
            l.add(l1);
        }
        return l;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        List<List<Integer>> result = zigzagLevelOrder(root);
        System.out.println(result);
    }
}
