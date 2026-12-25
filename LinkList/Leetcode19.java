package LinkList;
/**
 * Leetcode-19
 * Given the head of a linked list, remove the nth node from the end of the list and return its head.
 */
class Leetcode19 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode(){}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null || head.next==null) return null;
        int size=0;
        ListNode curr=head;
        while(curr!=null){
            size++;
            curr=curr.next;
        }
        //edge case 
        if(n==size) {
            head=head.next;
            return head;
        }
        ListNode prev=null;
        curr=head;
        int position=size+1-n;
        int idx=position-1;

        for(int i=0; i<idx; i++){
            prev=curr;
            curr=curr.next;
        }
        prev.next=curr.next;
        return head;
    }
    public ListNode removeNthFromEnd2(ListNode head, int n){
        if(head==null || head.next==null) return null;
        ListNode curr=head;
        for(int i=0; i<n; i++){
            curr=curr.next;
        }
        if(curr==null){
            head=head.next;
            return head;
        }
        ListNode prev=head;
        while(curr.next!=null){
            curr=curr.next;
            prev=prev.next;
        }
        prev.next=prev.next.next;
        return head;
    }
    public static void main(String[] args) {
        
    }
}