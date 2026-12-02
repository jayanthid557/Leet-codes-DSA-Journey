import java.util.*;

public class sameTree{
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


    static class SameTree {
        public boolean isSameTree(TreeNode p, TreeNode q) {
            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(p);
            queue.add(q);

            while (!queue.isEmpty()) {
                TreeNode first = queue.poll();
                TreeNode second = queue.poll();

                if (first == null && second == null) continue;
                if (first == null || second == null) return false;
                if (first.val != second.val) return false;

                queue.add(first.left);
                queue.add(second.left);
                queue.add(first.right);
                queue.add(second.right);
            }
            return true;
        }
    }

    public static void main(String[] args) {
        SameTree solver = new SameTree();

        TreeNode p1 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode q1 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        System.out.println("Test Case 1 (Expected: true): " + solver.isSameTree(p1, q1));


        TreeNode p2 = new TreeNode(1, new TreeNode(2), null);
        TreeNode q2 = new TreeNode(1, null, new TreeNode(2));
        System.out.println("Test Case 2 (Expected: false): " + solver.isSameTree(p2, q2));

        System.out.println("Test Case 3 (Expected: true): " + solver.isSameTree(null, null));
    }
}
