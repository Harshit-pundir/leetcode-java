class Solution {
    class Pair{
        char ch;
        int num ;

        Pair(char ch , int num){
            this.ch = ch;
            this.num = num;
        }
    }
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.num - b.num);

        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(char ch : map.keySet()){
            pq.offer(new Pair(ch,map.get(ch)));
        }

        int count = 0;
        while(map.size() > k){
            Pair curr = pq.poll();
            int num = curr.num;
            char ch = curr.ch;

            map.remove(ch);
            count += num;
        }

        return count;
    }
}