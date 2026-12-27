class Pair {
    int idx;
    int cost;

    Pair(int idx, int cost) {
        this.idx = idx;
        this.cost = cost;
    }
}

class Solution {
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(a.cost, b.cost)
);

int n = points.length;
boolean[] visited = new boolean[n];

pq.offer(new Pair(0, 0));

int count = 0;
int totalCost = 0;

while (count < n) {
    Pair temp = pq.poll();

    if (visited[temp.idx]) continue;

    visited[temp.idx] = true;
    count++;
    totalCost += temp.cost;

    for (int i = 0; i < n; i++) {
        if (visited[i]) continue;

        int cost =
            Math.abs(points[i][0] - points[temp.idx][0]) +
            Math.abs(points[i][1] - points[temp.idx][1]);

        pq.offer(new Pair(i, cost));
    }
}

return totalCost;
    }
}
