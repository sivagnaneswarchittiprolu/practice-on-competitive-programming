// LeetCode 142. Linked List Cycle II
// URL: https://leetcode.com/problems/linked-list-cycle-ii/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 46.9 MB | Submitted: 2026-06-30

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        int n = Integer.MIN_VALUE;
        if(head==null) return null;
        while(head!=null){
            if(head.val==n){
                return head;
            }
            head.val=n;
            head = head.next;
        }
        return null;
    }
}
