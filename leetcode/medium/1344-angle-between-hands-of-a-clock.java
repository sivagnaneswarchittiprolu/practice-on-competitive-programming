// LeetCode 1344. Angle Between Hands of a Clock
// URL: https://leetcode.com/problems/angle-between-hands-of-a-clock/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 44.8 MB | Submitted: 2026-06-18

class Solution {
    public double angleClock(int hour, int minutes) {
        double hh = Math.abs(30*hour + 0.5*minutes);
        double min = 6*minutes;
        double diff = Math.abs(hh-min);
        return Math.min(diff,360-diff);
    }
}
