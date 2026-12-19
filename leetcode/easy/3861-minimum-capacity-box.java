// LeetCode 3861. Minimum Capacity Box
// URL: https://leetcode.com/problems/minimum-capacity-box/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 44.8 MB | Submitted: 2026-03-08

class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        int a = 0 ;
        int idx = -1 ;
        int min = Integer.MAX_VALUE;
        for(int i : capacity){
            if(i>=itemSize && min>i){
                min = i;
                idx = a;
            }
            a++;
        }
        return idx;
    }
}
