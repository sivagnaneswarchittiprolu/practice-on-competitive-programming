// LeetCode 3790. Smallest All-Ones Multiple
// URL: https://leetcode.com/problems/smallest-all-ones-multiple/
// Difficulty: Medium | Language: java
// Runtime: 8 ms | Memory: 43 MB | Submitted: 2025-12-28

class Solution {
    public int minAllOneMultiple(int k) {
        int count  = 0 ;
        if(k%2==0 || k%5==0){
            return -1;
        }
        int r = 0;

        for (int length = 1; length <= k; length++) {
            r = (r * 10 + 1) % k;
            if (r == 0) {
                return length;
            }
        }
        return count;
    }
}
