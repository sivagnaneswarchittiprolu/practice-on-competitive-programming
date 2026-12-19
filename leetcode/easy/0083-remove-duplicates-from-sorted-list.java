// LeetCode 83. Remove Duplicates from Sorted List
// URL: https://leetcode.com/problems/remove-duplicates-from-sorted-list/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 45.3 MB | Submitted: 2026-07-02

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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null) return null;
        ListNode og = head;
        while(og!=null){
            int data = og.val;
            ListNode next = og.next;
            while(next!=null && next.val==data){
                next = next.next;
            }
            og.next = next;
            og = og.next;
        }
        return head;
    }
}
