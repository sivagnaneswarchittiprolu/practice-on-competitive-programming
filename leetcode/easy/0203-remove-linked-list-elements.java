// LeetCode 203. Remove Linked List Elements
// URL: https://leetcode.com/problems/remove-linked-list-elements/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 47.2 MB | Submitted: 2026-06-29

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
    public ListNode removeElements(ListNode head, int val) {
        if(head==null) return null;
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode og = dummy;
        while(og!=null && og.next!=null){
            if(og.next.val==val){
                og.next = og.next.next;
            }
            else og = og.next;
        }
        if(og.val==val) head=head.next;
        return dummy.next;
    }
}
