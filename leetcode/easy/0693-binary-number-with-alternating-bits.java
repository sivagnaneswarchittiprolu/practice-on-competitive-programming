// LeetCode 693. Binary Number with Alternating Bits
// URL: https://leetcode.com/problems/binary-number-with-alternating-bits/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 42.1 MB | Submitted: 2026-02-18

class Solution {
    public boolean hasAlternatingBits(int n) {
        int c = -1 ;
        while(n>0){
            int r = n%2;
            if(c==-1) c = r;
            else{
                if(c==1 && r!=0) return false;
                if(c==0 && r!=1) return false;
            } 
            c = r;
            n = n/2;
        }
        return true;
    }
}
