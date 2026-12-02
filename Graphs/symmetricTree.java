import java.util.*;

class symmetricTree{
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

    static class SymmetricTree {
        public boolean isSymmetric(TreeNode root) {
            if (root == null) return true;
            
            Queue<TreeNode> q = new LinkedList<>();
            q.add(root.left);
            q.add(root.right);

            while (!q.isEmpty()) {
                TreeNode l = q.poll();
                TreeNode r = q.poll();
                
                if (l == null && r == null) {
                    continue;
                }
                
                if (l == null || r == null || l.val != r.val) {
                    return false;
                }

                q.add(l.left);
                q.add(r.right);
                q.add(l.right);
                q.add(r.left);
            }

            return true;
        }
    }

    public static void main(String[] args) {
        SymmetricTree solver = new SymmetricTree();

        TreeNode root1 = new TreeNode(1,
            new TreeNode(2, new TreeNode(3), new TreeNode(4)),
            new TreeNode(2, new TreeNode(4), new TreeNode(3))
        );
        System.out.println("Test Case 1 (Expected: true): " + solver.isSymmetric(root1));

        TreeNode root2 = new TreeNode(1,
            new TreeNode(2, null, new TreeNode(3)),
            new TreeNode(2, null, new TreeNode(3))
        );
        System.out.println("Test Case 2 (Expected: false): " + solver.isSymmetric(root2));

        System.out.println("Test Case 3 (Expected: true): " + solver.isSymmetric(null));
    }
}
