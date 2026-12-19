// LeetCode 1266. Minimum Time Visiting All Points
// URL: https://leetcode.com/problems/minimum-time-visiting-all-points/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 45 MB | Submitted: 2026-01-12

class Solution {
    public int minTimeToVisitAllPoints(int[][] points) {
        int count = 0;
        int[] p1 = points[0];
        for(int i = 1 ; i < points.length;i++){
            int p2[] = points[i];
            int dx = p2[0]-p1[0];
            int dy = p2[1]-p1[1];
            count+=Math.max(Math.abs(dx),Math.abs(dy));
            p1=p2;
        }
        return count;
    }
}
