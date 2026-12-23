class LRUCache {
    private class ListNode {        
        int key;
        ListNode prev;
        ListNode next;
        ListNode(int key, ListNode prev, ListNode next) {
            this.key = key;
            this.prev = prev;
            this.next = next;
        }
    }
    int cap, size;
    Map<Integer, Integer> cache;
    Map<Integer, ListNode> nodes;
    ListNode head, tail;
    public LRUCache(int capacity) {
        cap = capacity;
        cache = new HashMap<>();
        nodes = new HashMap<>();
        head = new ListNode(-1, null, null);
        tail = new ListNode(-1, head, null);
        head.next = tail;
        size = 0;
    }
    
    public int get(int key) {
        if(!nodes.containsKey(key)) return -1;
        ListNode node = nodes.get(key);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = tail.prev;
        node.next = tail;
        tail.prev.next = node;
        tail.prev = node;
        return cache.get(key);
    }
    
    public void put(int key, int value) {
        cache.put(key, value);
        tail.prev = new ListNode(key, tail.prev, tail);
        tail.prev.prev.next = tail.prev;
        nodes.put(key, tail.prev);
        size++;
        if(size > cap) {
            cache.remove(head.next.key);
            nodes.remove(head.next.key);
            head.next = head.next.next;
            head.next.prev = head;
            size--;
        }
    }
}
