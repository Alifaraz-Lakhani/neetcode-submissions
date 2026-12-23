class Solution {
    public Node cloneGraph(Node node) {
        if (node == null)
            return null;

        Map<Node, Node> mpp = new HashMap<>();
        Deque<Node> q = new ArrayDeque<>();

        mpp.put(node, new Node(node.val));
        q.offerLast(node);

        // Pass 1: Clone all nodes
        while (!q.isEmpty()) {
            Node temp = q.pollFirst();

            for (Node e : temp.neighbors) {
                if (!mpp.containsKey(e)) {
                    mpp.put(e, new Node(e.val));
                    q.offerLast(e);
                }
            }
        }

        // Pass 2: Connect cloned nodes
        for (Map.Entry<Node, Node> entry : mpp.entrySet()) {
            Node key = entry.getKey();
            Node value = entry.getValue();

            for (Node neigh : key.neighbors) {
                value.neighbors.add(mpp.get(neigh));
            }
        }

        return mpp.get(node);
    }
}