class Solution {
    public int countComponents(int n, int[][] edges) {
        int count = 0;
        boolean[] vis = new boolean[n];

        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        for(int i=0;i<n;i++){
            if(!vis[i]){
                count++;
                dfs(adj, i, vis);
            }
        }

        return count;
    }
    private void dfs(List<List<Integer>> adj, int curr, boolean[] vis){
        vis[curr] = true;
        for(int neighbour : adj.get(curr)){
            if(!vis[neighbour]){
                dfs(adj, neighbour, vis);
            }
        }
    }
}
