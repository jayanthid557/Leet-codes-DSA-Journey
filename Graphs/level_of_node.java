import java.util.*;

public class level_of_node{
    public static int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        if (adj == null || adj.isEmpty()) {
            return -1;
        }

        int dis = 0;
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[adj.size()];

        q.add(0);
        visited[0] = true;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int curr = q.poll();

                if (curr == x) {
                    return dis;
                }

                for (int it : adj.get(curr)) {
                    if (!visited[it]) {
                        visited[it] = true;
                        q.add(it);
                    }
                }
            }
            dis++;
        }

        return -1;
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Sample undirected graph:
        // Level 0: 0
        // Level 1: 1, 2
        // Level 2: 3, 4
        addEdge(adj, 0, 1);
        addEdge(adj, 0, 2);
        addEdge(adj, 1, 3);
        addEdge(adj, 2, 4);

        int targetNode = 4;
        int level = nodeLevel(adj, targetNode);
        System.out.println("Level of node " + targetNode + ": " + level); // Output: 2
    }

    private static void addEdge(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
}
