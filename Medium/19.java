/*
19. Remove Nth Node From End of List
https://leetcode.com/problems/remove-nth-node-from-end-of-list/

Approach: Two pointer technique.
We move fast ahead first to create a fixed gap. Moving both pointers at the same speed preserves that gap. 
When fast reaches the end, slow automatically reaches the correct position that is one node before the node to be removed.
*/

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode slow,fast;
        slow=fast=dummy;
        for(int i=0;i<=n;i++)
            fast=fast.next; // Move N+1 positions
        while(fast!=null)
        {
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        head=dummy.next;
        return head;
    }
}
// Definition for singly-linked list.
class ListNode {
     int val;
     ListNode next;
     ListNode() {}
     ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }