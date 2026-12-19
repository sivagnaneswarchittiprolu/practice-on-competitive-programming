// LeetCode 3834. Merge Adjacent Equal Elements
// URL: https://leetcode.com/problems/merge-adjacent-equal-elements/
// Difficulty: Medium | Language: java
// Runtime: 70 ms | Memory: 133.1 MB | Submitted: 2026-02-08

class Solution {
    public List<Long> mergeAdjacent(int[] nums) {
        Stack<Long> st = new Stack<>();
        for(int i : nums){
            long curr = i ;
            while(!st.isEmpty() && st.peek()==curr){
                curr += st.pop();
            }
            st.add(curr);
        }
        return new ArrayList<>(st);
    }
}
