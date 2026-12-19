// LeetCode 25. Reverse Nodes in k-Group
// URL: https://leetcode.com/problems/reverse-nodes-in-k-group/
// Difficulty: Hard | Language: java
// Runtime: 1 ms | Memory: 46.7 MB | Submitted: 2026-06-30

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;
        
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        
        ListNode pointerGroupPrev = dummy;
        
        while (true) {
            ListNode kth = getKthNode(pointerGroupPrev, k);
            if (kth == null) break; 
            
            ListNode pointerGroupNext = kth.next; 
            
            ListNode prev = pointerGroupNext; 
            ListNode curr = pointerGroupPrev.next;
            
            while (curr != pointerGroupNext) {
                ListNode nextNode = curr.next;
                curr.next = prev;
                prev = curr;
                curr = nextNode;
            }
            
            ListNode temp = pointerGroupPrev.next; 
            pointerGroupPrev.next = kth;         
            pointerGroupPrev = temp;             
        }
        
        return dummy.next;
    }
    
    private ListNode getKthNode(ListNode curr, int k) {
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }
}
