// 328. Odd Even Linked List
// https://leetcode.com/problems/odd-even-linked-list/

class Solution {
    public ListNode oddEvenList(ListNode head) {
        ListNode odd=head;
        if(head==null || head.next==null)
            return head;
        ListNode even=head.next;
        ListNode evenhead=head.next;
        while(even!=null && even.next!=null)
        {
            odd.next=odd.next.next;
            odd=odd.next;
            even.next=even.next.next;
            even=even.next;
        }
        odd.next=evenhead;
        return head;
    }
}
 // Definition for singly-linked list.
class ListNode 
 {
     int val;
     ListNode next;
     ListNode() {}
     ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 }