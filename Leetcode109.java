public class Leetcode109 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public TreeNode sortedListToBST(ListNode head) {
        if(head==null) return null;
        if(head.next==null) return new TreeNode(head.val);
        int n=0;
        ListNode curr=head;
        while (curr!=null) {
            n++;
            curr=curr.next;
        }
        int mid=n/2;
        int idx=0;
        ListNode prev=null;
        curr=head;
        while (idx!=mid) {
            prev=curr;
            idx++;
            curr=curr.next;    
        }
        if(prev!=null) prev.next=null;
        TreeNode root=new TreeNode(curr.val);
        root.left=sortedListToBST(head);
        root.right=sortedListToBST(curr.next);
        return root;
    }
}
