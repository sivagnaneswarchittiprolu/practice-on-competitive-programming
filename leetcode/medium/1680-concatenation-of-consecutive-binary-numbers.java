// LeetCode 1680. Concatenation of Consecutive Binary Numbers
// URL: https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/
// Difficulty: Medium | Language: java
// Runtime: 930 ms | Memory: 103.3 MB | Submitted: 2026-02-28

class Solution {
    public int concatenatedBinary(int n) {
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n ; i++){
            sb.append(Integer.toBinaryString(i));
        }
        String str = sb.toString();
        int m = 1000000007;
        long ret = 0 ;
        for(int i = 0 ; i < str.length() ; i++){
            int ch = str.charAt(i)-'0';
            ret = ((ret*2)%m+ch)%m;
            // ret += (1<<ch
            // System.out.println((1<<i)%m);
        }
        return (int)ret;
    }
}
