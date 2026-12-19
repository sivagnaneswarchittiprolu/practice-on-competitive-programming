// LeetCode 3833. Count Dominant Indices
// URL: https://leetcode.com/problems/count-dominant-indices/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 46.4 MB | Submitted: 2026-02-08

class Solution {
    public int dominantIndices(int[] nums) {
        int count = 1;
        int n = nums.length;
        int sum = nums[n-1] ;
        int ans = 0 ;
        for(int i = n - 2 ; i >= 0 ; i--){
            double avg = sum/(double)count;
            if(nums[i]>avg) ans++;
            sum+=nums[i];
            count++;
        }
        return ans;
    }
}
