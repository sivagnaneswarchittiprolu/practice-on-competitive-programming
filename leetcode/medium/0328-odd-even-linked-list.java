// LeetCode 328. Odd Even Linked List
// URL: https://leetcode.com/problems/odd-even-linked-list/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 46.5 MB | Submitted: 2026-01-30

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
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null) return head;
        List<Integer> even = new ArrayList<>();
        List<Integer> odd = new ArrayList<>();
        int i = 0 ;
        ListNode og = head;
        while(og!=null){
            if(i%2==0) even.add(og.val);
            else odd.add(og.val);
            og = og.next;
            i++;
        }
        og = head;
        while(og!=null && (!even.isEmpty())){
            og.val = even.remove(0);
            og = og.next;
        }
        while(og!=null && (!odd.isEmpty())){
            og.val = odd.remove(0);
            og = og.next;
        }
        return head;
    }
}
