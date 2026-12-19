/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length == 0) return null;
        return divide(lists, 0, lists.length - 1);
    }
    private ListNode divide(ListNode[] lists, int l, int r) {
        if(l == r) return lists[l];
        int m = l + (r - l) / 2;
        ListNode l1 = divide(lists, l, m);
        ListNode l2 = divide(lists, m + 1, r);
        return conquer(l1, l2);
    }
    private ListNode conquer(ListNode l1, ListNode l2) {
        ListNode head = new ListNode(-1), cur = head;
        while(l1 != null && l2 != null) {
            if(l1.val <= l2.val) {
                cur.next = l1;
                l1 = l1.next;
            } else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }
        while(l1 != null) {
            cur.next = l1;
            l1 = l1.next;
            cur = cur.next;
        }
        while(l2 != null) {
            cur.next = l2;
            l2 = l2.next;
            cur = cur.next;
        }
        return head.next;
    }
}
