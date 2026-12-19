// LeetCode 1732. Find the Highest Altitude
// URL: https://leetcode.com/problems/find-the-highest-altitude/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 42.9 MB | Submitted: 2026-06-19

class Solution {
    public int largestAltitude(int[] gain) {
        int max = 0 ;
        int sum = 0;
        for(int i = 0 ; i < gain.length ; i++){
            sum+=gain[i];
            max = Math.max(max,sum);
        }
        return max;
    }
}
