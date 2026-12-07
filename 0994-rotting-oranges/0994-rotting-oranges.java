class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
      
        Queue<int[]> q = new LinkedList<>();
        int freshOrange = 0;
        int time = 0;

        // Count fresh oranges and add all rotten oranges to the queue
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) {
                    freshOrange++;
                }
                else if (grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                }
            }
        }

        if (freshOrange == 0) {
            return 0;
        }

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                // Remove the current rotten orange
                int[] rottenLoc = q.remove();
                int r = rottenLoc[0];
                int c = rottenLoc[1];

                // Four possible directions: Up, Down, Left, Right
                int[][] neighbour = {
                    {r - 1, c},
                    {r + 1, c},
                    {r, c - 1},
                    {r, c + 1}
                };

                // Check all four neighbouring cells
                for (int[] neb : neighbour) {

                    int nr = neb[0];
                    int nc = neb[1];

                    // Skip if out of bounds, empty, or already rotten
                    if (nr < 0 || nc < 0 || nr >= n || nc >= m ||
                        grid[nr][nc] == 0 || grid[nr][nc] == 2) {
                        continue;
                    }

                    grid[nr][nc] = 2;           // Make the fresh orange rott
                    freshOrange--;              // Decrease the fresh orange count
                    q.add(new int[]{nr, nc});   // Add newly rotten orange to the queue
                }
            }

            time++;
            // If all fresh oranges are rotten, return the time
            if (freshOrange == 0) {
                return time;
            }
        }
        return -1;
    }
}