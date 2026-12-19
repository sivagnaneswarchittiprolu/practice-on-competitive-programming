// LeetCode 3754. Concatenate Non-Zero Digits and Multiply by Sum I
// URL: https://leetcode.com/problems/concatenate-non-zero-digits-and-multiply-by-sum-i/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.4 MB | Submitted: 2026-07-07

class Solution {
    public long sumAndMultiply(int n) {
        int x = 0 ;
        int sum = 0 ;
        int ten = 1 ;
        while(n>0){
            int a = n%10;
            n/=10;
            if(a!=0){x+=a*ten;
            sum+=a;
            ten*=10;}
        }
        return (long)sum*x;
    }
}
