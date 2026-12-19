// LeetCode 2095. Delete the Middle Node of a Linked List
// URL: https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 202.8 MB | Submitted: 2026-06-15

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if(head==null || head.next==null) return null;
        ListNode s = head;
        ListNode f = head;
        ListNode prev=null;
        while(f!=null && f.next!=null){
            prev = s;
            s = s.next;
            f = f.next.next;
        }
        prev.next = s.next;
        return head;
    }
}
