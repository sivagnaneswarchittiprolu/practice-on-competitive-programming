// LeetCode 24. Swap Nodes in Pairs
// URL: https://leetcode.com/problems/swap-nodes-in-pairs/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 43.1 MB | Submitted: 2026-02-23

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
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode og = head;
        while(og!=null && og.next!=null){
            int temp = og.val;
            og.val = og.next.val;
            og.next.val = temp;
            og = og.next.next;
        }
        return head;
    }
}
