import java.util.*;

class level_order_traverse {
    public static class TreeNode {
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

    static class LevelOrderTraverse {
        public List<List<Integer>> levelOrder(TreeNode root) {
            List<List<Integer>> l = new ArrayList<>();
            Queue<TreeNode> q = new LinkedList<>();

            if (root == null) {
                return l;
            }
            q.add(root);

            while (!q.isEmpty()) {
                int size = q.size();
                List<Integer> l1 = new ArrayList<>();

                for (int i = 0; i < size; i++) {
                    TreeNode curr = q.poll();
                    l1.add(curr.val);

                    if (curr.left != null) {
                        q.add(curr.left);
                    }
                    if (curr.right != null) {
                        q.add(curr.right);
                    }
                }

                l.add(l1);
            }

            return l;
        }
    }

    public static void main(String[] args) {
        LevelOrderTraverse solver = new LevelOrderTraverse();

        TreeNode root1 = new TreeNode(3,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
        System.out.println("Test Case 1 (Expected: [[3], [9, 20], [15, 7]]): " + solver.levelOrder(root1));

        TreeNode root2 = new TreeNode(1);
        System.out.println("Test Case 2 (Expected: [[1]]): " + solver.levelOrder(root2));

        System.out.println("Test Case 3 (Expected: []): " + solver.levelOrder(null));
    }
}
