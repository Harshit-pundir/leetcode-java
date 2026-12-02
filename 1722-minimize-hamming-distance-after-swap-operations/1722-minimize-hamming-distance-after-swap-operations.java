class Solution {
    int[] parent;
    public int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b){
        int pa = find(a);
        int pb = find(b);

        if(pa != pb){
            parent[pa] = pb;
        }
    }
    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        int n = source.length;
        parent = new int[n];

        for(int i = 0; i < n; i++){
            parent[i] = i;
        }

        for(int[] swap : allowedSwaps){
            union(swap[0] , swap[1]);
        }

        HashMap<Integer,HashMap<Integer,Integer>> map =  new HashMap<>();
        for(int i = 0; i < n; i++){
            int root = find(i);
            map.putIfAbsent(root,new HashMap<>());
            HashMap<Integer,Integer> m = map.get(root);
            m.put(source[i] , m.getOrDefault(source[i],0)+1);

        }

        int ans = 0;

        for(int i = 0; i < n; i++){
            int root = find(i);
            HashMap<Integer,Integer> m = map.get(root);
            if(m.getOrDefault(target[i], 0) > 0){
                m.put(target[i], m.get(target[i]) - 1);
            } else {
                ans++;
            }
        }

        return ans;
    }
}