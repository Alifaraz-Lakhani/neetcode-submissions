class Node {
    String from;
    PriorityQueue<String> to;

    Node(String from) {
        this.from = from;
        to = new PriorityQueue<>();
    }
}

class Solution {
    Map<String, Node> mpp = new HashMap<>();

    public void dfs(String src, List<String> ans) {
        Node temp = mpp.get(src);

        while (!temp.to.isEmpty()) {
            String s = temp.to.poll();
            dfs(s, ans);
        }

        ans.add(src);
    }

    public List<String> findItinerary(List<List<String>> tickets) {

        for (List<String> s : tickets) {
            Node from = mpp.computeIfAbsent(
                s.get(0), k -> new Node(k));

            mpp.computeIfAbsent(
                s.get(1), k -> new Node(k));

            from.to.add(s.get(1));
        }

        List<String> ans = new ArrayList<>();

        dfs("JFK", ans);

        Collections.reverse(ans);
        return ans;
    }
}