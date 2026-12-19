// LeetCode 141. Linked List Cycle
// URL: https://leetcode.com/problems/linked-list-cycle/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 46.8 MB | Submitted: 2026-06-30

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
    public boolean hasCycle(ListNode head) {
        int n = Integer.MIN_VALUE;
        if(head==null) return false;
        while(head!=null){
            if(head.val==n){
                return true;
            }
            head.val = n;
            head = head.next;
        }
        return false;
    }
}
