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
        ListNode s = head, f = head, s2 = head, prev = null;
        int res = 0;
        while (f != null && f.next != null) {
            s = s.next;
            f = f.next.next;
        }
        while (s != null) {
            ListNode tmp = s.next;
            s.next = prev;
            prev = s;
            s = tmp;
        }
        s = prev;
        while (s != null) {
            res = Math.max(res, s.val + s2.val);
            s = s.next;
            s2 = s2.next;
        }
        return res;
    }
}