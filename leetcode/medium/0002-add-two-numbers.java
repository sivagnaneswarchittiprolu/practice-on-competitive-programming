// LeetCode 2. Add Two Numbers
// URL: https://leetcode.com/problems/add-two-numbers/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 46.5 MB | Submitted: 2026-05-30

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
    boolean prev = false;
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if(l1==null && l2==null) return null;
        if(l1==null) return l2;
        if(l2==null) return l1;
        ListNode start = new ListNode(0);
        ListNode og = start;
        int carry = 0;
        while(l1!=null || l2!=null){
            int a = 0 ;
            if(l1!=null){
                a = l1.val;
                l1 = l1.next;
            }
            int b = 0 ;
            if(l2!=null){
                b = l2.val;
                l2 = l2.next;
            }
            int sum = a+b+carry;
            ListNode nn = new ListNode();
            nn.val = sum%10;
            carry = 0;
            carry = sum/10;
            og.next=nn;
            og = og.next;
        }
        if(carry>0){
            ListNode node = new ListNode(carry);
            og.next = node;
        }
        return start.next;
    }
}
