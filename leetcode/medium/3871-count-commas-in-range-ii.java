// LeetCode 3871. Count Commas in Range II
// URL: https://leetcode.com/problems/count-commas-in-range-ii/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 42.6 MB | Submitted: 2026-03-15

class Solution {
    public long countCommas(long n) {
        if(n<1000) return 0;
        long start = 1000 ;
        long count = 0;
        while(start<=n){
            count += (n-start+1);
            start *= 1000;
        }
        return count;
    }
}
