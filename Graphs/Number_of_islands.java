import java.util.*;

public class Number_of_islands {
    static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int spc = 0;
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (!visited[r][c] && grid[r][c] == '1') {
                    bfs(r, c, visited, grid);
                    spc++;
                }
            }
        }

        return spc;
    }

    static void bfs(int row, int col, boolean[][] vis, char[][] adj) {
        int m = adj.length;
        int n = adj[0].length;
        vis[row][col] = true;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{row, col});

        int[] drow = {-1, 1, 0, 0};
        int[] dcol = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            for (int i = 0; i < 4; i++) {
                int nrow = r + drow[i];
                int ncol = c + dcol[i];

                if (nrow >= 0 && nrow < m && ncol >= 0 && ncol < n
                    && !vis[nrow][ncol] && adj[nrow][ncol] == '1') {
                    vis[nrow][ncol] = true;
                    q.offer(new int[]{nrow, ncol});
                }
            }
        }
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };

        int result = numIslands(grid);
        System.out.println("Number of islands: " + result);
    }
}
