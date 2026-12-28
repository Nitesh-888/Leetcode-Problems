package LinkList;
public class Leetcode237 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }
    public void deleteNode(ListNode node) {
        ListNode curr=node;
        ListNode next=node.next;
        while(next.next!=null){
            curr.val=next.val;
            curr=curr.next;
            next=next.next;
        }
        curr.val=next.val;
        curr.next=null;
    }
}
