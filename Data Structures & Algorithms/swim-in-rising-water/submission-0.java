class DSU {
    int[] parent, size;

    DSU(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    boolean union(int x, int y) {
        int a = find(x);
        int b = find(y);

        if (a == b) return false;

        if (size[a] >= size[b]) {
            parent[b] = a;
            size[a] += size[b];
        } else {
            parent[a] = b;
            size[b] += size[a];
        }

        return true;
    }
}

class Solution {
    int[][] dirn = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public int swimInWater(int[][] grid) {
        int n = grid.length;

        DSU dsu = new DSU(n * n);

        // Map elevation to coordinates
        int[][] pos = new int[n * n][2];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                pos[grid[i][j]] = new int[]{i, j};
            }
        }

        boolean[][] active = new boolean[n][n];

        for (int t = 0; t < n * n; t++) {

            int x = pos[t][0];
            int y = pos[t][1];

            active[x][y] = true;

            for (int[] dir : dirn) {
                int a = x + dir[0];
                int b = y + dir[1];

                if (a < 0 || a >= n || b < 0 || b >= n)
                    continue;

                if (active[a][b]) {
                    dsu.union(x * n + y, a * n + b);
                }
            }

            if (active[0][0] && active[n-1][n-1] &&
                dsu.find(0) == dsu.find(n*n - 1)) {
                return t;
            }
        }

        return -1;
    }
}