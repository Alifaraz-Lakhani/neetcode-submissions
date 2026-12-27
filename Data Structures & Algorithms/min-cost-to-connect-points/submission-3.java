
class DSU {
    int[] parent;
    int[] size;

    DSU(int n) {
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (parent[x] == x) return x;

        return parent[x] = find(parent[x]);
    }

    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) return false;

        if (size[rootX] >= size[rootY]) {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        } else {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        }

        return true;
    }
}

class Edge {
    int u, v, cost;

    Edge(int u, int v, int cost) {
        this.u = u;
        this.v = v;
        this.cost = cost;
    }
}

class Solution {
    public int minCostConnectPoints(int[][] points) {

        int n = points.length;
        List<Edge> edges = new ArrayList<>();

        // Generate all possible edges
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                int cost =
                    Math.abs(points[i][0] - points[j][0]) +
                    Math.abs(points[i][1] - points[j][1]);

                edges.add(new Edge(i, j, cost));
            }
        }

        // Sort edges by ascending cost
        edges.sort(
            (a, b) -> Integer.compare(a.cost, b.cost)
        );

        DSU dsu = new DSU(n);

        int totalCost = 0;
        int count = 0;

        for (Edge e : edges) {

            // Accept edge only if it doesn't create a cycle
            if (dsu.union(e.u, e.v)) {
                totalCost += e.cost;
                count++;
            }

            // A spanning tree requires n - 1 edges
            if (count == n - 1) break;
        }

        return totalCost;
    }
}