// LeetCode 116. Populating Next Right Pointers in Each Node
// URL: https://leetcode.com/problems/populating-next-right-pointers-in-each-node/
// Difficulty: Medium | Language: java
// Runtime: 2 ms | Memory: 46.3 MB | Submitted: 2026-07-12

/*
// Definition for a Node.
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
};
*/

class Solution {
    public Node connect(Node root) {
        while(root==null) return root;
        Node og = root;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int qs = q.size();
            Node prev = null;
            for(int i = 0 ; i < qs ; i++){
                Node nn = q.remove();
                nn.next = prev;
                prev = nn;
                if(nn.right!=null) q.add(nn.right);
                if(nn.left!=null) q.add(nn.left);
            }
        }
        return root;
    }
}
