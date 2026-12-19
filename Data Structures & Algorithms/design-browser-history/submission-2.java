class BrowserHistory {
    private class ListNode {
        ListNode prev;
        ListNode next;
        String url;
        ListNode(String url, ListNode prev, ListNode next) {
            this.url = url;
            this.prev = prev;
            this.next = next;
        }
    }
    private ListNode head, cur;
    public BrowserHistory(String homepage) {
        ListNode head = new ListNode(homepage, null, null);
        cur = head;
    }
    
    public void visit(String url) {
        cur.next = new ListNode(url, cur, null);
        cur = cur.next;
    }
    
    public String back(int steps) {
        while(steps-- > 0 && cur.prev != null) {
            cur = cur.prev;
        }
        return cur.url;
    }
    
    public String forward(int steps) {
        while(steps-- > 0 && cur.next != null) {
            cur = cur.next;
        }
        return cur.url;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */