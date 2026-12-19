// LeetCode 2220. Minimum Bit Flips to Convert Number
// URL: https://leetcode.com/problems/minimum-bit-flips-to-convert-number/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 42.2 MB | Submitted: 2026-03-20

class Solution {
    public int minBitFlips(int start, int goal) {
        int count = 0;
        for(int i = 0 ; i < 31 ; i++){
            int bit1 = (start & (1<<i))==0 ? 0 : 1;
            int bit2 = (goal & (1<<i))==0 ? 0 : 1;
            if(bit1!=bit2) count++;
        }
        return count;
    }
}
