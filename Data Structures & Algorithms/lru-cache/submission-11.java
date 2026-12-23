class LRUCache {
    private class ListNode {        
        int[] map;
        ListNode prev, next;
        ListNode(int[] map, ListNode prev, ListNode next) {
            this.map = map; this.prev = prev; this.next = next;
        }
    }
    private int cap, size;
    private Map<Integer, ListNode> cache;
    private ListNode head, tail;
    public LRUCache(int capacity) {
        cap = capacity;
        cache = new HashMap<>();
        head = new ListNode(new int[0], null, null);
        tail = new ListNode(new int[0], head, null);
        head.next = tail;
        size = 0;
    }
    public int get(int key) {
        if(!cache.containsKey(key)) return -1;
        ListNode node = cache.get(key);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = tail.prev;
        node.next = tail;
        tail.prev.next = node;
        tail.prev = node;
        return node.map[1];
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)) {
            cache.get(key).map[1] = value;
            get(key);
            return;
        }
        tail.prev = new ListNode(new int[] {key, value}, tail.prev, tail);
        tail.prev.prev.next = tail.prev;
        cache.put(key, tail.prev);
        size++;
        if(size > cap) {
            cache.remove(head.next.map[0]);
            head.next = head.next.next;
            head.next.prev = head;
            size--;
        }
    }
}
