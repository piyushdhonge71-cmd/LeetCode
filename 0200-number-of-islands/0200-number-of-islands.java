class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;

        // Traverse every cell of the grid
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == '1') {
                    dfs(grid, i, j);
                    count++;
                }
            }
        }
        return count;
    }

    public static void dfs(char[][] grid, int r, int c) {
        int n = grid.length;
        int m = grid[0].length;

        // Base condition:
        if (r < 0 || c < 0 || r >= n || c >= m || grid[r][c] == '0') {
            return;
        }
              
        grid[r][c] = '0';        // Mark the current land cell as visited

        dfs(grid, r - 1, c);
        dfs(grid, r + 1, c);
        dfs(grid, r, c - 1);
        dfs(grid, r, c + 1);
    }
}