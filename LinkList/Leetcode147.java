package LinkList;
public class Leetcode147 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public ListNode insertionSortList(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode curr=head.next;
        head.next=null;
        while (curr!=null) {
            ListNode next=curr.next;
            if(head.val>curr.val){
                curr.next=head;
                head=curr;
                curr=next;
                continue;
            }
            ListNode temp=head.next;
            ListNode prev=head;
            while (temp!=null) {
                if(temp.val>curr.val){
                    break;
                }
                prev=temp;
                temp=temp.next;
            }
            prev.next=curr;
            curr.next=temp;
            curr=next;
        }
        return head;
    }
}
