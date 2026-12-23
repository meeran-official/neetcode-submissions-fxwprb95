class LRUCache {
    private class ListNode {        
        int key, val;
        ListNode prev, next;
        ListNode(int key, int val) {
            this.key = key; 
            this.val = val;
        }
    }
    private int cap;
    private Map<Integer, ListNode> cache;
    private ListNode head, tail;
    public LRUCache(int capacity) {
        cap = capacity;
        cache = new HashMap<>();
        head = new ListNode(0, 0); tail = new ListNode(0, 0);
        head.next = tail; tail.prev = head;
    }
    private void remove(ListNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    private void insert(ListNode node) {
        node.prev = tail.prev;
        node.next = tail;
        tail.prev.next = node;
        tail.prev = node;
    }
    public int get(int key) {
        if(!cache.containsKey(key)) return -1;
        ListNode node = cache.get(key);
        remove(node);
        insert(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)) remove(cache.get(key));
        ListNode node = new ListNode(key, value);
        insert(node);
        cache.put(key, node);
        if(cache.size() > cap) {
            cache.remove(head.next.key);
            remove(head.next);
        }
    }
}
