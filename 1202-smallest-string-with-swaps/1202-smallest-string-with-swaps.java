class Solution {

    int[] parent;

    public int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];

        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for(List<Integer> pair : pairs) {

            int a = pair.get(0);
            int b = pair.get(1);

            int pa = find(a);
            int pb = find(b);

            if(pa != pb) {
                parent[pa] = pb;
            }
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for(int i = 0; i < n; i++) {

            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        StringBuilder ans = new StringBuilder();

        for(int i = 0; i < n; i++) {

            int root = find(i);

            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }
}