import java.util.LinkedList;
import java.util.Queue;

public class Leetcode116 {
    class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node() {}
        
        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, Node _left, Node _right, Node _next) {
            val = _val;
            left = _left;
            right = _right;
            next = _next;
        }
    }
    public Node connect(Node root) {
        if(root==null) return null;
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        q.add(null);
        while (!q.isEmpty()) {
            Node curr=q.remove();
            if(curr==null){
                if(!q.isEmpty()) q.add(curr);
                continue;
            }
            curr.next=q.peek();
            if(curr.left!=null) {
                q.add(curr.left);
                q.add(curr.right);
            }
            
        }
        return root;
    }

    //More Optimal approach
    public Node connect1(Node root){
        if(root==null) return null;
        if(root.left!=null){
            root.left.next=root.right;
            root.right.next=(root.next==null)?null:root.next.left;
            connect(root.left);
            connect(root.right);
        }
        return root;
    }
    public static void main(String[] args) {
        
    }
}
