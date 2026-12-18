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
        ListNode s = head, f = head.next;
        Map<Integer, Integer> map = new HashMap<>();
        int n = 0;
        while(f != null && f.next != null) {
            map.put(n++, s.val);
            s = s.next;
            f = f.next.next;
        }
        map.put(n, s.val);
        s = s.next;
        int max = 0;
        while(s != null) {
            max = Math.max(max, map.get(n--) + s.val);
            s = s.next;
        }
        return max;
    }
}