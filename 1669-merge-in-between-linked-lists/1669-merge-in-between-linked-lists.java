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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode fir = list1, sec = list1;

        int c1 = 0, c2 = 0;

        while (c1 < a-1) {
            fir = fir.next;
            c1++;
        }

        while (c2 < b+1) {
            sec = sec.next;
            c2++;
        }
        ListNode last = list2;
        while (last.next != null) {
            last = last.next;
        }
        fir.next = list2;
        if (sec != null) {
            last.next = sec;
        }

        return list1;
    }
}