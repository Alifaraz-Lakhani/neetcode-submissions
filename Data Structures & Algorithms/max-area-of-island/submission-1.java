class Solution {
    int[][] dirn = {
        {-1, 0},
        {0, -1},
        {1, 0},
        {0, 1}
    };

    public int dfs(int[][] grid, int[][] visited,
                    int i, int j, int m, int n) {

        visited[i][j] = 1;
        int size=1;
        for (int[] dir : dirn) {
            int a = i + dir[0];
            int b = j + dir[1];

            if (a < 0 || a >= m || b < 0 || b >= n)
                continue;

            if (visited[a][b] == 0 && grid[a][b] == 1){
                size+=dfs(grid, visited, a, b, m, n);
            }
                
        }
        return size;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] visited = new int[m][n];
        int ans = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (visited[i][j] == 0 && grid[i][j] == 1) {
                    ans=Math.max(ans, dfs(grid, visited, i, j, m, n));
                }
            }
        }

        return ans;
    }
}
    
