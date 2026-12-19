// LeetCode 125. Valid Palindrome
// URL: https://leetcode.com/problems/valid-palindrome/
// Difficulty: Easy | Language: java
// Runtime: 180 ms | Memory: 60.9 MB | Submitted: 2026-07-07

class Solution {
    public boolean isPalindrome(String s) {
        if(s.length()<=1) return true;
        char a = s.charAt(0);
        char b = s.charAt(s.length()-1);
        a = Character.toLowerCase(a);
        b = Character.toLowerCase(b);
        if(!((a>='a' && a<='z') || (a>='0' && a<='9'))) return isPalindrome(s.substring(1,s.length()));
        if(!((b>='a' && b<='z') || (b>='0' && b<='9'))) return isPalindrome(s.substring(0,s.length()-1));
        if(b==a) return isPalindrome(s.substring(1,s.length()-1));
        return false;
    }
}
