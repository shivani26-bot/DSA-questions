class Solution {
    public Node flatten(Node head) {
        if(head==null) return head;
        Node curr= head;
        while(curr!=null){
            if(curr.child!=null){
                Node temp=curr.child;
                while(temp.next!=null){
                    temp=temp.next;
                }

                temp.next=curr.next;
                if(curr.next!=null){
                curr.next.prev=temp;
                }
                
                curr.next=curr.child;
                curr.child.prev=curr;
                curr.child=null;

            }

            curr=curr.next;
        }
        return head;
    }
}