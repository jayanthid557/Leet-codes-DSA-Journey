import java.util.*;

public class Bipartite_Graph {

    public static boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] vis = new int[n];
        Arrays.fill(vis, -1);

        for (int i = 0; i < n; i++) {
            if (vis[i] == -1) {
                Queue<Integer> q = new LinkedList<>();
                q.add(i);
                vis[i] = 0;

                while (!q.isEmpty()) {
                    int curr = q.poll();

                    for (Integer it : adj.get(curr)) {
                        if (vis[it] == -1) {
                            vis[it] = 1 - vis[curr];
                            q.add(it);
                        } else if (vis[it] == vis[curr]) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Test Case 1: Bipartite Graph (4 vertices, square cycle: 0-1-2-3-0)
        int v1 = 4;
        ArrayList<ArrayList<Integer>> adj1 = new ArrayList<>();
        for (int i = 0; i < v1; i++) adj1.add(new ArrayList<>());
        adj1.get(0).addAll(Arrays.asList(1, 3));
        adj1.get(1).addAll(Arrays.asList(0, 2));
        adj1.get(2).addAll(Arrays.asList(1, 3));
        adj1.get(3).addAll(Arrays.asList(0, 2));

        System.out.println("Output 1 (Expected: true): " + isBipartite(adj1));

        // Test Case 2: Non-Bipartite Graph (3 vertices, triangle cycle: 0-1-2-0)
        int v2 = 3;
        ArrayList<ArrayList<Integer>> adj2 = new ArrayList<>();
        for (int i = 0; i < v2; i++) adj2.add(new ArrayList<>());
        adj2.get(0).addAll(Arrays.asList(1, 2));
        adj2.get(1).addAll(Arrays.asList(0, 2));
        adj2.get(2).addAll(Arrays.asList(0, 1));

        System.out.println("Output 2 (Expected: false): " + isBipartite(adj2));
    }
}
