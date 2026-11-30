class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        ListNode beforeCut= list1;
        for(int i=0;i<a-1;i++){
            beforeCut=beforeCut.next;
        }

        ListNode afterCut=beforeCut.next;

        for(int i=a;i<b;i++){
            afterCut=afterCut.next;
        }

        ListNode temp=list2;
        while(temp.next!=null){
            temp=temp.next;
        }

        temp.next=afterCut.next;
        beforeCut.next=list2;
        return list1;
        
    }
}