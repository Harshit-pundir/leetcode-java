class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String, Integer> map = new HashMap<>();

        int n = s1.length();
        int m = s2.length();
        int i = 0;
        while(i < n){
            int temp = i;
            while(i < n && s1.charAt(i) != ' ') i++;
            String word = s1.substring(temp,i);
            map.put(word,map.getOrDefault(word,0)+1);
            i++;
        }
        i = 0;
        while(i < m){
            int temp = i;
            while(i < m && s2.charAt(i) != ' ') i++;
            String word = s2.substring(temp,i);
            map.put(word,map.getOrDefault(word,0)+1);
            i++;
        }
        ArrayList<String> res = new ArrayList<>();
        for(String word : map.keySet()){
            if(word != " " && map.get(word) == 1) res.add(word);
        }

        String[] ans = new String[res.size()];
        i = 0;
        for(String word : res) ans[i++] = word;
        return ans;
    }
}