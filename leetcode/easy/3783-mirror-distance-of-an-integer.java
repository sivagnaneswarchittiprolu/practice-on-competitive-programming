// LeetCode 3783. Mirror Distance of an Integer
// URL: https://leetcode.com/problems/mirror-distance-of-an-integer/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.6 MB | Submitted: 2026-04-18

class Solution {
    public int mirrorDistance(int n) {
        int org = n ;
        int rev = 0 ;
        while(n>0){
            int a = n%10;
            rev = rev*10 + a;
            n= n/10;
        }
        return Math.abs(org  - rev);
    }
}
