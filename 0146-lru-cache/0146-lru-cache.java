class LRUCache {

    HashMap<Integer, Integer> map;
    ArrayList<Integer> list;
    int capacity;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        list = new ArrayList<>();
        this.capacity = capacity;
    }

    public int get(int key) {

        if (!map.containsKey(key)) return -1;

        list.remove(Integer.valueOf(key));
        list.add(key);

        return map.get(key);
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {
            map.put(key, value);
            list.remove(Integer.valueOf(key));
            list.add(key);
            return;
        }

        if (map.size() == capacity) {
            int lru = list.remove(0);
            map.remove(lru);
        }

        map.put(key, value);
        list.add(key);
    }
}