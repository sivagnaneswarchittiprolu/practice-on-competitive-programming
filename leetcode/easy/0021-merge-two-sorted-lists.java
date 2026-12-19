// LeetCode 21. Merge Two Sorted Lists
// URL: https://leetcode.com/problems/merge-two-sorted-lists/
// Difficulty: Easy | Language: java
// Runtime: 2 ms | Memory: 44.4 MB | Submitted: 2026-02-18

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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null && list2==null) return null;
        if(list1==null && list2!=null) return list2;
        if(list1!=null && list2==null) return list1;
        ListNode og = list1;
        while(og.next!=null){
            og = og.next;
        }
        og.next = list2;
        og = list1;
        List<Integer> li = new ArrayList<>();
        while(og!=null){
            li.add(og.val);
            og = og.next;
        }
        og = list1;
        Collections.sort(li);
        while(og!=null){
            og.val = li.remove(0);
            og = og.next;
        }
        return list1;
    }
}
