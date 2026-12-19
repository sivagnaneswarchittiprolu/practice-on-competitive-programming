// LeetCode 430. Flatten a Multilevel Doubly Linked List
// URL: https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 43.6 MB | Submitted: 2026-06-27

/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if(head==null) return head;
        Node curr = head;
        while(curr!=null){
            Node child = curr.child;

            if(child!=null){
                child.prev = curr;
                Node currchild = child;
                Node next = curr.next;
                while(child.next!=null){
                    child = child.next;
                }
                curr.next = currchild;
                child.next = next;
                if(next!=null)next.prev = child;
                curr.child = null;
            }
            curr = curr.next;
        }

        return head;
    }
}
