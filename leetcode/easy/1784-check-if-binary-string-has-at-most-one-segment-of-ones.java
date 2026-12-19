// LeetCode 1784. Check if Binary String Has at Most One Segment of Ones
// URL: https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.1 MB | Submitted: 2026-03-06

class Solution {
    public boolean checkOnesSegment(String s) {
        return !s.contains("01");
    }
}
