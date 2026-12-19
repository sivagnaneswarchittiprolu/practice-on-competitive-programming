// LeetCode 3612. Process String with Special Operations I
// URL: https://leetcode.com/problems/process-string-with-special-operations-i/
// Difficulty: Medium | Language: java
// Runtime: 4 ms | Memory: 55.8 MB | Submitted: 2026-06-16

class Solution {
    public String processStr(String s) {
        StringBuilder str = new StringBuilder();
        for(char c : s.toCharArray()){
            if(c>='a' && c<='z') str.append(c);
            if(str.length()>=1 && c=='*')str.deleteCharAt(str.length()-1);
            if(c=='#') str.append(str.toString());
            if(c=='%') str.reverse();
        }
        return str.toString();
    }
}
