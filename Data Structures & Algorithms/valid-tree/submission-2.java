class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (var c : edges) {
            adj.get(c[0]).add(c[1]);
            adj.get(c[1]).add(c[0]);
        }

        Set<Integer> visited = new HashSet<>();
        Deque<Integer> q = new ArrayDeque<>();

        q.offerLast(0);
        visited.add(0);

        while (!q.isEmpty()) {
            int x = q.pollFirst();

            for (int y : adj.get(x)) {
                if (visited.contains(y)) continue;

                visited.add(y);
                q.offerLast(y);
            }
        }

        return visited.size() == n;
    }
}