// LeetCode 92. Reverse Linked List II
// URL: https://leetcode.com/problems/reverse-linked-list-ii/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 43.3 MB | Submitted: 2026-06-29

class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        //beforeLeftNode => bL
        //leftNode => lN 
        if(head.next == null || left == right) return head;

        //finding bL and lN
        ListNode bL = head, lN = head;
        for(int i = 1; i < left; i++) {
            bL = lN;
            lN = lN.next;
        }

        //reverse logic
        ListNode curr = head, prev = null;
        for(int i = 1; i <= right; i++) {
            if(i >= left) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
                continue;
            }
            prev = curr;
            curr = curr.next;
        }

        //edge case : when left == 1
        if(left == 1) {
            head = prev;
        }else {
            bL.next = prev;
        }


        lN.next = curr;
        return head;
    }
}
