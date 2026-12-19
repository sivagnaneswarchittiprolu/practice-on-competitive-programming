// LeetCode 3954. Sum of Compatible Numbers in Range I
// URL: https://leetcode.com/problems/sum-of-compatible-numbers-in-range-i/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.7 MB | Submitted: 2026-06-07

class Solution {
    public int sumOfGoodIntegers(int n, int k) {
        int sum = 0;
        for(int i = Math.max(1,n-k);i<=n+k;i++){
            if((n&i)==0) sum+=i;
        }
        return sum;
    }
}
