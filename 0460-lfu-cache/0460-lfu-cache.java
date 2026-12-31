class LFUCache {
    class Node {
        int key, value, freq;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    class DoublyLinkedList {
        Node head, tail;
        int size;

        DoublyLinkedList() {
            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;
        }

        public void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        public void insertAtHead(Node node) {
            node.next = head.next;
            node.prev = head;

            head.next.prev = node;
            head.next = node;

            size++;
        }

        public Node removeLRU() {
            if (size == 0) return null;

            Node lru = tail.prev;
            remove(lru);

            return lru;
        }
    }

    HashMap<Integer, Node> map;
    HashMap<Integer, DoublyLinkedList> freqMap;

    int capacity, minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        freqMap = new HashMap<>();
        minFreq = 0;
    }

    public void increaseFrequency(Node node) {
        int oldFreq = node.freq;

        DoublyLinkedList oldList = freqMap.get(oldFreq);
        oldList.remove(node);

        if (oldFreq == minFreq && oldList.size == 0) minFreq++;

        node.freq++;
        DoublyLinkedList newList = freqMap.get(node.freq);

        if (newList == null) {
            newList = new DoublyLinkedList();
            freqMap.put(node.freq, newList);
        }
        newList.insertAtHead(node);
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        Node node = map.get(key);
        increaseFrequency(node);

        return node.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) return;

        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            increaseFrequency(node);
            return;
        }

        if (map.size() == capacity) {
            DoublyLinkedList list = freqMap.get(minFreq);
            Node lru = list.removeLRU();
            map.remove(lru.key);
        }

        Node node = new Node(key, value);
        map.put(key, node);

        DoublyLinkedList list = freqMap.get(1);

        if (list == null) {
            list = new DoublyLinkedList();
            freqMap.put(1, list);
        }
        list.insertAtHead(node);
        minFreq = 1;
    }
}
