// LeetCode 28. Find the Index of the First Occurrence in a String
// URL: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
// Difficulty: Easy | Language: java
// Runtime: 12 ms | Memory: 43.4 MB | Submitted: 2026-02-18

class Solution {
    public int strStr(String haystack, String needle) {
        int n = needle.length();
        for(int i = 0 ; i < haystack.length()-n+1 ; i++){
            String str = haystack.substring(i,i+n);
            if(str.equals(needle)) return i;
            System.out.println(str);
        }
        return -1;
    }
}
