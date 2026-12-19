class MyLinkedList {
    private class ListNode {
        ListNode prev;
        ListNode next;
        int val;
        ListNode(int val, ListNode prev, ListNode next) {
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }
    private ListNode head, tail;
    private int size;
    public MyLinkedList() {
        head = new ListNode(-1, null, null);
        tail = new ListNode(-1, head, null);
        head.next = tail;
        size = 0;
    }
    
    public int get(int index) {
        if(index >= size) return -1;
        ListNode cur = head;
        while(index-- >= 0) {
            cur = cur.next;
        }
        return cur.val;
    }
    
    public void addAtHead(int val) {
        head.next = new ListNode(val, head, head.next);
        head.next.next.prev = head.next;
        size++;
    }
    
    public void addAtTail(int val) {
        tail.prev = new ListNode(val, tail.prev, tail);
        tail.prev.prev.next = tail.prev;
        size++;
    }
    
    public void addAtIndex(int index, int val) {
        if(index > size) return;
        if(index == 0) {
            addAtHead(val); // check if this void return can be transitive
            return;
        }
        if(index == size) {
            addAtTail(val);
            return;
        }
        ListNode cur = head.next;
        while(index-- > 1) {
            cur = cur.next;
        }
        cur.next = new ListNode(val, cur, cur.next);
        cur.next.next.prev = cur.next;
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index >= size) return;
        ListNode cur = head;
        while(index-- > 0) {
            cur = cur.next;
        }
        cur.next = cur.next.next;
        cur.next.prev = cur;
        size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */