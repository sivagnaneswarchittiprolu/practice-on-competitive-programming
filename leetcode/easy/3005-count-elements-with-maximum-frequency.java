// LeetCode 3005. Count Elements With Maximum Frequency
// URL: https://leetcode.com/problems/count-elements-with-maximum-frequency/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.7 MB | Submitted: 2026-07-10

class Solution {
    public int maxFrequencyElements(int[] nums) {
        byte[] freq = new byte[101];
        byte max = 0, res = 0;
        for (int n : nums) {
            byte f = ++freq[n];
            if (f > max) {
                max = f; res = f;
            } else if (f == max) 
                res += f;
        }
        return res;
    }
}
