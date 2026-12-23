class Solution {
    public void dfs(int i, List<List<Integer>> adj, int [] visited, int n){
        visited[i]=1;
        for(var x : adj.get(i)){
            if(visited[x]==0) dfs(x, adj, visited, n);
        }
    }
    public int countComponents(int n, int[][] edges) {
        int [] visited = new int [n];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(var c : edges){
            adj.get(c[0]).add(c[1]);
            adj.get(c[1]).add(c[0]);
        }
        int ans=0;
        for(int i=0; i<n; i++){
            if(visited[i]==1) continue;
            ans++;
            dfs(i, adj, visited, n);
        }
        return ans;
    }
}
