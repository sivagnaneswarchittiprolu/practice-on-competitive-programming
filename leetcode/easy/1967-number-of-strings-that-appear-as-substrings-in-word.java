// LeetCode 1967. Number of Strings That Appear as Substrings in Word
// URL: https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.7 MB | Submitted: 2026-06-29

class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int count = 0;
        for(String str : patterns){
            if(word.contains(str)){
                count++;
            }
        }
        return count;
    }
}
