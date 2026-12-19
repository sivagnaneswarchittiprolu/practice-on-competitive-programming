// LeetCode 744. Find Smallest Letter Greater Than Target
// URL: https://leetcode.com/problems/find-smallest-letter-greater-than-target/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 46.5 MB | Submitted: 2026-01-31

class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        for(char i:letters){
            if(i>target) return i;
        }
        return letters[0];
    }
}
