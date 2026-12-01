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
    public ListNode reverseBetween(ListNode head, int left, int right) {
      ListNode dummy= new ListNode(0,head);
      
        ListNode leftNode=dummy;
        //move leftnode ot the node just before position left
        for(int i=0;i<left-1;i++){
            leftNode=leftNode.next;
        }

// first node in reversal range;
        ListNode curr=leftNode.next;

        // move each next node to front of the reversed section
        for(int i=left;i<right;i++){
            
             ListNode nextNode=curr.next;
            curr.next=nextNode.next;
            nextNode.next=leftNode.next;
            leftNode.next=nextNode;
        }
    
return dummy.next;

    }
}