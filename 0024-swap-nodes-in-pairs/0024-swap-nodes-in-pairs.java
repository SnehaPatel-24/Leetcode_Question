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
    public ListNode swapPairs(ListNode head) {
        
        if(head == null || head.next == null) return head;
        ListNode newnode = head.next;
        ListNode prev = null, curr = head , next = head.next;
        while(next!=null){
            ListNode a = next.next;
            next.next = curr;
            curr.next = a;
            if(prev!=null) prev.next = next;
            prev = curr;
            if(curr.next!=null)  curr = curr.next;
            else break;
            if(curr.next!=null)  next = curr.next;
            else break;
        }
        return newnode;

    }
}