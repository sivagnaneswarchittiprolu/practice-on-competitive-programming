// LeetCode 138. Copy List with Random Pointer
// URL: https://leetcode.com/problems/copy-list-with-random-pointer/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 46.5 MB | Submitted: 2026-06-30

/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null) return null;
        Map<Node,Node> map = new HashMap<>();
        Node og = head;
        while(og!=null){
            map.put(og,new Node(og.val));
            og = og.next;
        }
        og = head;
        while(og!=null){
            Node nn = map.get(og);
            nn.next = map.get(og.next);
            nn.random = map.get(og.random);
            og = og.next;
        }
        return map.get(head);
    }
}
