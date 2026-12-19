// LeetCode 3959. Check Good Integer
// URL: https://leetcode.com/problems/check-good-integer/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.4 MB | Submitted: 2026-06-14

class Solution {
    public boolean checkGoodInteger(int n) {
        int sm = 0 ;
        int sum = 0;
        while(n>0){
            int a = n%10;
            sum+=a;
            sm+=a*a;
            n/=10;
        }
        return sm-sum>=50;
    }
}
