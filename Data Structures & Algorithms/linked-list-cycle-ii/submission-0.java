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
    public ListNode detectCycle(ListNode head) {
        ListNode s = head, f = head;
        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
            if(f == s) break;
        }
        if (f == null || f.next == null) return null;
        ListNode s2 = head;
        while (s2 != s) {
            s2 = s2.next;
            s = s.next;
        }
        return s2;
    }
}
