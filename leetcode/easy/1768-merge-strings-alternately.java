// LeetCode 1768. Merge Strings Alternately
// URL: https://leetcode.com/problems/merge-strings-alternately/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.3 MB | Submitted: 2026-01-30

class Solution {
    public String mergeAlternately(String word1, String word2) {
        int a = 0 ;
        int b = 0 ;
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < Math.max(word1.length(),word2.length()) ; i++){
            if(i<word1.length()){
                sb.append(word1.charAt(i));
            }
            if(i<word2.length()){
                sb.append(word2.charAt(i));
            }
        }
        return sb.toString();
    }
}
