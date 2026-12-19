// LeetCode 234. Palindrome Linked List
// URL: https://leetcode.com/problems/palindrome-linked-list/
// Difficulty: Easy | Language: java
// Runtime: 7 ms | Memory: 99.7 MB | Submitted: 2026-03-02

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
    public boolean isPalindrome(ListNode head) {
        List<Integer> li = new ArrayList<>();
        ListNode og = head;
        while(og!=null){
            li.add(og.val);
            og = og.next;
        }
        int l = 0 ;
        int n = li.size()-1;
        while(l<=n){
            if(li.get(l)!=li.get(n))return false;
            l++;
            n--;
        }
        return true;
    }
}
