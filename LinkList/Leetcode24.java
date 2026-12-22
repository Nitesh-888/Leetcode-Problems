package LinkList;

public class Leetcode24 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode(){}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode curr=head;
        ListNode nextNext=curr.next.next;
        head=curr.next;
        head.next=curr;
        curr.next=nextNext;
        ListNode prev=curr;
        curr=nextNext;
        while(curr!=null && curr.next!=null){
            nextNext=curr.next.next;
            prev.next=curr.next;
            curr.next.next=curr;
            curr.next=nextNext;
            prev=curr;
            curr=nextNext;
        }
        return head;
    }
    public static void main(String[] args) {
        
    }
}
