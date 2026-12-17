import java.util.*;

public class rotten_oranges {
    public static void main(String[] args) {
        rotten_oranges solver = new rotten_oranges();

        int[][] grid1 = {
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };
        System.out.println("Test Case 1 Output: " + solver.orangesRotting(grid1));

        int[][] grid2 = {
            {2, 1, 1},
            {0, 1, 1},
            {1, 0, 1}
        };
        System.out.println("Test Case 2 Output: " + solver.orangesRotting(grid2));

        int[][] grid3 = {
            {0, 2}
        };
        System.out.println("Test Case 3 Output: " + solver.orangesRotting(grid3));
    }

    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!q.isEmpty()) {
            int size = q.size();
            int oc = 0;
            for (int k = 0; k < size; k++) {
                int[] curr = q.poll();
                oc += bfs(grid, q, curr[0], curr[1]);
            }
            if (oc > 0) {
                fresh -= oc;
                count++;
            }
        }

        if (fresh > 0) {
            return -1;
        }

        return count;
    }

    int bfs(int[][] grid, Queue<int[]> q, int r, int c) {
        int m = grid.length;
        int n = grid[0].length;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int oc = 0;
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];
            if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
                oc++;
                grid[nr][nc] = 2;
                q.offer(new int[]{nr, nc});
            }
        }
        return oc;
    }
}
