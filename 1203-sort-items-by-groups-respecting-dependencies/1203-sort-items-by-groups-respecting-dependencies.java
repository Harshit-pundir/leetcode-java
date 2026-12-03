class Solution {
    public List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int n) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        while(!q.isEmpty()) {

            int node = q.poll();
            ans.add(node);

            for(int next : graph[node]) {
                indegree[next]--;

                if(indegree[next] == 0) {
                    q.add(next);
                }
            }
        }

        return ans;
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        int totalGroups = m;

        for(int i = 0; i < n; i++) {
            if(group[i] == -1) {
                group[i] = totalGroups;
                totalGroups++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[totalGroups];

        for(int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for(int i = 0; i < totalGroups; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        for(int i = 0; i < n; i++) {

            for(int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                if(group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, totalGroups);
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);

        if(groupOrder.size() != totalGroups || itemOrder.size() != n) {
            return new int[0];
        }

        List<Integer>[] groupItems = new ArrayList[totalGroups];

        for(int i = 0; i < totalGroups; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for(int item : itemOrder) {
            groupItems[group[item]].add(item);
        }

        List<Integer> result = new ArrayList<>();

        for(int g : groupOrder) {
            result.addAll(groupItems[g]);
        }

        int[] answer = new int[n];

        for(int i = 0; i < n; i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }
}
