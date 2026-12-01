import java.util.*;

class BFS {
    public static void main(String[] args) {
        int v = 5;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
        
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(0).add(2);
        adj.get(2).add(0);
        adj.get(1).add(3);
        adj.get(3).add(1);
        adj.get(2).add(4);
        adj.get(4).add(2);

        System.out.println("BFS Traversal: " + bfs(v, adj));
    }

    static ArrayList<Integer> bfs(int v, ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> ans = new ArrayList<>();
        if (v <= 0) return ans;

        boolean[] visited = new boolean[v];
        Queue<Integer> q = new ArrayDeque<>();

        q.add(0);
        visited[0] = true; // visiting node

        while (!q.isEmpty()) {
            Integer node = q.poll();
            ans.add(node);

            for (Integer it : adj.get(node)) {
                if (!visited[it]) {
                    visited[it] = true;
                    q.add(it); // adding neighbours to queue
                }
            }
        }
        return ans;
    }
}
