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
    public int pairSum(ListNode head) {
        ListNode s = head, f = head, prev = null;
        while(f != null && f.next != null) {
            f = f.next.next;
            ListNode tmp = s.next;
            s.next = prev;
            prev = s;
            s = tmp;
        }
        int res = 0;
        while(s != null) {
            res = Math.max(res, prev.val + s.val);
            s = s.next;
            prev = prev.next;
        }
        return res;
    }
}