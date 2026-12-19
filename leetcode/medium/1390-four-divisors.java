// LeetCode 1390. Four Divisors
// URL: https://leetcode.com/problems/four-divisors/
// Difficulty: Medium | Language: java
// Runtime: 29 ms | Memory: 46.4 MB | Submitted: 2026-01-04

class Solution {
    public int sumFourDivisors(int[] nums) {
        int sum = 0 ;
        for(int i:nums){
            int cs=0;
            int count = 0;
            for(int j = 1 ; j*j <= i ; j++){
                if(i%j==0){
                    count++;
                    cs+=j;
                    int d = i/j;
                    if(j!=d) {
                        count++;
                        cs+=d;
                    }
                }
            }
            if(count==4) sum+=cs;
        }
        return sum==0 ? 0 : sum;
    }
}
