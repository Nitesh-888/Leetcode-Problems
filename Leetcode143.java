public class Leetcode143 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public void reorderList(ListNode head) {
        if(head==null || head.next==null) return;
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode curr=slow.next;
        slow.next=null;
        ListNode prev=null;
        while (curr!=null) {
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        ListNode curr1=head;
        ListNode curr2=prev;
        while (curr2!=null) {
            ListNode next1=curr1.next;
            ListNode next2=curr2.next;
            curr1.next=curr2;
            curr2.next=next1;
            curr1=next1;
            curr2=next2;
        }
    }
}
