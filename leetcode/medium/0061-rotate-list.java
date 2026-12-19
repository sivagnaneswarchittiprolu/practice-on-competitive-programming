// LeetCode 61. Rotate List
// URL: https://leetcode.com/problems/rotate-list/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 44.4 MB | Submitted: 2026-06-29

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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || k==0) return head;
        ListNode og = head;
        ListNode end = null;
        int len = 0 ;
        while(og!=null){
            len++;
            end = og;
            og = og.next;
        }
        end.next = head;
        k = k%len;
        og = head;
        int diff = len-k-1;
        ListNode next = og.next;
        while(diff--!=0){
            next = next.next;
           og = og.next;
        }
        og.next = null;
        return next;
    }
}
