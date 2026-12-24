class Pair {
    int dest, cost;

    Pair(int d, int c) {
        dest = d;
        cost = c;
    }
}

class Node {
    int val;
    List<Pair> neighbors = new ArrayList<>();
}

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Node[] arr = new Node[n + 1];

        for (int i = 1; i <= n; i++) {
            arr[i] = new Node();
            arr[i].val = i;
        }

        // Build graph
        for (var c : times) {
            arr[c[0]].neighbors.add(new Pair(c[1], c[2]));
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.cost, b.cost)
        );

        pq.offer(new Pair(k, 0));

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();

            // Skip outdated entries
            if (curr.cost > dist[curr.dest]) continue;

            for (Pair neigh : arr[curr.dest].neighbors) {
                int newCost = curr.cost + neigh.cost;

                if (newCost < dist[neigh.dest]) {
                    dist[neigh.dest] = newCost;
                    pq.offer(new Pair(neigh.dest, newCost));
                }
            }
        }

        int ans = 0;

        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}