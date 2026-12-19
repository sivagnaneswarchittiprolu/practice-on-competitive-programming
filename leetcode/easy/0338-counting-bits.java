// LeetCode 338. Counting Bits
// URL: https://leetcode.com/problems/counting-bits/
// Difficulty: Easy | Language: java
// Runtime: 7 ms | Memory: 48.8 MB | Submitted: 2026-01-30

class Solution {
    public int[] countBits(int n) {
        int arr[] = new int[n+1];
        for(int i = 0 ; i < n+1 ; i++){
            int count = 0 ;
            for(int j = 0 ; j < 32 ; j++){
                if(((1<<j)&i)!=0) count++;
            }
            arr[i] = count;
        }
        return arr;
    }
}
