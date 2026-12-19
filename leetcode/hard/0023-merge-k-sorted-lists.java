// LeetCode 23. Merge k Sorted Lists
// URL: https://leetcode.com/problems/merge-k-sorted-lists/
// Difficulty: Hard | Language: java
// Runtime: 5 ms | Memory: 46.8 MB | Submitted: 2026-02-23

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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for(ListNode i : lists){
            while(i!=null){
                q.add(i.val);
                i = i.next;
            }
        }
        ListNode og = null;
        ListNode ret = null;
        while(!q.isEmpty()){
            ListNode nn = new ListNode(q.remove());
            if(og==null){
                og = nn;
                ret = og;
                continue;
            }
            og.next = nn;
            og = nn;
        }
        return ret;
    }
}
