package LinkList;

import java.util.ArrayList;
import java.util.Collections;

class Leetcode148 {
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(){}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public static ListNode getMid(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static ListNode mergesort(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode mid=getMid(head);
        ListNode head2=mid.next;
        mid.next=null;
        ListNode leftHead = mergesort(head);
        ListNode rightHead = mergesort(head2);
        return merge(leftHead, rightHead);
    }

    public static ListNode merge(ListNode head1, ListNode head2){
        ListNode curr1=head1;
        ListNode curr2=head2;
        ListNode temp=new ListNode();
        ListNode curr=temp;
        while(curr1!=null && curr2!=null){
            if(curr1.val<curr2.val){
                curr.next=curr1;
                curr1=curr1.next;
                curr=curr.next;
            }else{
                curr.next=curr2;
                curr2=curr2.next;
                curr=curr.next;
            }
        }
        while(curr1!=null){
            curr.next=curr1;
            curr1=curr1.next;
            curr=curr.next;
        }
        while(curr2!=null){
            curr.next=curr2;
            curr2=curr2.next;
            curr=curr.next;
        }
        return temp.next;
    }


    // Another simple way 
        public ListNode sortList(ListNode head) {
        if(head==null) return head;
        ListNode curr=head;
        ArrayList<Integer> list=new ArrayList<>();
        while(curr!=null){
            list.add(curr.val);
            curr=curr.next;
        }
        Collections.sort(list);
        curr=head;
        int idx=0;
        while(curr!=null){
            curr.val=list.get(idx++);
            curr=curr.next;
        }
        return head;
    }
    public static void main(String[] args) {
        
    }
}