// LeetCode 58. Length of Last Word
// URL: https://leetcode.com/problems/length-of-last-word/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.4 MB | Submitted: 2026-06-20

class Solution {
    public int lengthOfLastWord(String s) {
        String[] arr = s.split(" ");
        return arr[arr.length-1].length();
    }
}
