class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
        }

        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ans.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++){
            boolean[] vis = new boolean[n];
            dfs(i,i,vis,adj,ans);
        }

        return ans;
    }

    public void dfs(int src, int node , boolean[] vis , ArrayList<ArrayList<Integer>> adj ,
    List<List<Integer>> ans){
        vis[node] = true;

        for(int neigh : adj.get(node)){
            if(!vis[neigh]){
                ans.get(neigh).add(src);
                dfs(src,neigh,vis,adj,ans);
            }
        }
    }
}