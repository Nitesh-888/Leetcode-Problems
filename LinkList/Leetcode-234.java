package LinkList;
import java.util.ArrayList;
/**
 * Leetcode-234
 * Given the head of a singly linked list, return true if it is a palindrome or false otherwise.
 */
class Leetcode234 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode(){}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public boolean isPalindrome(ListNode head) {
        ListNode curr=head;
        ArrayList<Integer> arr=new ArrayList<>();
        while(curr!=null){
            arr.add(curr.val);
            curr=curr.next;
        }
        int i=0, j=arr.size()-1;
        while(i<j){
            if(arr.get(i)!=arr.get(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    //slow-fast pointer approach
    public boolean isPalindrome2(ListNode head) {
        if(head==null || head.next==null) return true;
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode prev=null;
        ListNode curr=slow;
        ListNode next=curr.next;
        while(next!=null){
            curr.next= prev;
            prev=curr;
            curr=next;
            next=next.next;
        }
        curr.next=prev;

        ListNode curr1=head;
        ListNode curr2=curr;
        while(curr2!=null){
            if(curr1.val!=curr2.val) return false;
            curr1=curr1.next;
            curr2=curr2.next;
        }
        return true;
    }
    public static void main(String[] args) {
        
    }
}