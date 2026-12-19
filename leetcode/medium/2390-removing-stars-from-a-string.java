// LeetCode 2390. Removing Stars From a String
// URL: https://leetcode.com/problems/removing-stars-from-a-string/
// Difficulty: Medium | Language: java
// Runtime: 542 ms | Memory: 52.3 MB | Submitted: 2026-01-31

class Solution {
    public String removeStars(String s) {
        String str = "";

        Stack<Character> st = new Stack<>();
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch!='*') st.add(ch);
            if(i+1<s.length() && s.charAt(i+1)=='*'){
                st.pop();
            }
        }
        while(!st.isEmpty()){
            str=st.pop()+str;
        }
        return str;
    }
}
