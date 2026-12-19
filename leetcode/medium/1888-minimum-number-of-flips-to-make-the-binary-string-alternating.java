// LeetCode 1888. Minimum Number of Flips to Make the Binary String Alternating
// URL: https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/
// Difficulty: Medium | Language: java
// Runtime: 18 ms | Memory: 46.8 MB | Submitted: 2026-03-07

class Solution {
    public int minFlips(String s) {
        int stringLength = s.length();
        String alternatingPattern = "01";
      
        int mismatchCount = 0;
        for (int i = 0; i < stringLength; ++i) {
            if (s.charAt(i) != alternatingPattern.charAt(i & 1)) {
                ++mismatchCount;
            }
        }
        int minFlipsNeeded = Math.min(mismatchCount, stringLength - mismatchCount);
        for (int i = 0; i < stringLength; ++i) {
            if (s.charAt(i) != alternatingPattern.charAt(i & 1)) {
                --mismatchCount;
            }
            if (s.charAt(i) != alternatingPattern.charAt((i + stringLength) & 1)) {
                ++mismatchCount;
            }
            minFlipsNeeded = Math.min(minFlipsNeeded, Math.min(mismatchCount, stringLength - mismatchCount));
        }
      
        return minFlipsNeeded;
    }
}
