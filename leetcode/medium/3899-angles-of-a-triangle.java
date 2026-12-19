// LeetCode 3899. Angles of a Triangle
// URL: https://leetcode.com/problems/angles-of-a-triangle/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 49.6 MB | Submitted: 2026-04-12

class Solution {
    public double[] internalAngles(int[] sides) {
        long a = sides[0];
        long b = sides[1];
        long c = sides[2];

        if(a+b<=c || b+c<=a || a+c<=b) return new double[0];

        double A = Math.acos((double)(b*b+c*c-a*a)/(2*b*c));
        double B = Math.acos((double)(-b*b+c*c+a*a)/(2*a*c));
        double C = Math.acos((double)(b*b-c*c+a*a)/(2*b*a));

        double[] angles = new double[3];
        angles[0] = Math.toDegrees(A);
        angles[1] = Math.toDegrees(B);
        angles[2] = Math.toDegrees(C);

        Arrays.sort(angles);
        return angles;
    }
}
