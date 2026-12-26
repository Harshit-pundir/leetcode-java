class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i<bulbs.size(); i++){
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
        }

        for(int i = 0; i<bulbs.size(); i++){
            if(map.get(bulbs.get(i)) %2 != 0 && !result.contains(bulbs.get(i))) result.add(bulbs.get(i));
        }
        Collections.sort(result);
        return result;
    }
}