class Solution {

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        int target = graph.length - 1;

        dfs(0, target, graph, path, result);

        return result;
    }

    private void dfs(int node, int target, int[][] graph,
                     List<Integer> path, List<List<Integer>> result) {

        path.add(node);

        if(node == target) {
            result.add(new ArrayList<>(path));
            path.remove(path.size() - 1);
            return;
        }

        for(int neigh : graph[node]) {
            dfs(neigh, target, graph, path, result);
        }

        path.remove(path.size() - 1);
    }
}