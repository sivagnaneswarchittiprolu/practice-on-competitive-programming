// LeetCode 2130. Maximum Twin Sum of a Linked List
// URL: https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/
// Difficulty: Medium | Language: java
// Runtime: 16 ms | Memory: 118.4 MB | Submitted: 2026-06-14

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
    public int pairSum(ListNode head) {
        Deque<Integer> dq = new ArrayDeque<>();
        ListNode og = head;
        while(og!=null){
            dq.add(og.val);
            og = og.next;
        }
        int max = Integer.MIN_VALUE;
        while(!dq.isEmpty()){
            int p = dq.removeFirst();
            int q = dq.removeLast();
            max = Math.max(p+q,max);
        }
        return max;
    }
}
