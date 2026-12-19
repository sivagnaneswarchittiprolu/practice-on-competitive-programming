// LeetCode 509. Fibonacci Number
// URL: https://leetcode.com/problems/fibonacci-number/
// Difficulty: Easy | Language: java
// Runtime: 10 ms | Memory: 42.1 MB | Submitted: 2026-07-09

class Solution {
    public int fib(int n) {
        if(n==0) return 0;
        if(n==1) return 1;
        return fib(n-1)+fib(n-2);
    }
}
