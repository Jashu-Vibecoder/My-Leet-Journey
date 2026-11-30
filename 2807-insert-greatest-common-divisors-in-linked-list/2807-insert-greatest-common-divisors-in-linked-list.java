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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode dum1 = head;
        ListNode dum2 = dum1.next;

        while (dum1.next != null) {
            int a = Math.max(dum1.val, dum2.val);
            int b = Math.min(dum1.val, dum2.val);
            ListNode newVal= new ListNode(gcd(a,b));
            dum1.next = newVal;
            newVal.next = dum2;

            dum1 = dum1.next.next;
            dum2 = dum1.next;
        }

        return head;

    }

    public static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

}