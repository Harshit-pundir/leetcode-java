class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        HashSet<Integer> set = new HashSet<>();

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                if(!set.contains(ch-'0')){
                    pq.offer(ch-'0');
                    set.add(ch-'0');
                }
            }
        }

        if(pq.size() <= 1) return -1;
        pq.poll();
        return pq.poll();
    }
}