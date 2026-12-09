import java.util.*;

class Populating_next_right_null {
    static class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node() {}

        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, Node _left, Node _right, Node _next) {
            val = _val;
            left = _left;
            right = _right;
            next = _next;
        }
    }

    public static Node connect(Node root) {
        if (root == null) {
            return null;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                Node curr = q.poll();

                if (i < size - 1) {
                    curr.next = q.peek();
                } else {
                    curr.next = null;
                }

                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }
        }

        return root;
    }

    public static void printTreeNextPointers(Node root) {
        Node levelStart = root;
        while (levelStart != null) {
            Node curr = levelStart;
            Node nextLevelStart = null;

            while (curr != null) {
                System.out.print(curr.val + " -> ");
                
                if (nextLevelStart == null) {
                    if (curr.left != null) nextLevelStart = curr.left;
                    else if (curr.right != null) nextLevelStart = curr.right;
                }
                curr = curr.next;
            }
            System.out.println("null");
            levelStart = nextLevelStart;
        }
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(7);

        root = connect(root);

        System.out.println("Level-by-level next pointers:");
        printTreeNextPointers(root);
    }
}
