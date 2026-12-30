package LinkList;

import java.util.Random;

public class Leetcode382{
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    class Solution {
        int len;
        ListNode head;
        public Solution(ListNode head) {
            len=getLen(head);
            this.head=head;
        }
        private int getLen(ListNode head){
            ListNode curr=head;
            int count=0;
            while (curr!=null) {
                curr=curr.next;
                count++;
            }
            return count;
        }
        public int getRandom() {
            int tarIdx=(int)(Math.random()*len);
            int idx=0;
            ListNode curr=head;
            while (idx!=tarIdx) {
                curr=curr.next;
                idx++;
            }
            return curr.val;
        }
    }
    //optimal approach (to follow the follow ups)
    class Solution1 {
        private ListNode head;
        private Random rand;

        public Solution1(ListNode head) {
            this.head = head;
            this.rand = new Random();
        }

        public int getRandom() {
            ListNode curr = head;
            int chosenVal = curr.val;
            int scope = 1;

            while (curr != null) {
                // Pick current node with probability 1 / scope
                if (rand.nextInt(scope) == 0) {
                    chosenVal = curr.val;
                }
                curr = curr.next;
                scope++;
            }

            return chosenVal;
        }
    }

}