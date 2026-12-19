// LeetCode 1658. Minimum Operations to Reduce X to Zero
// URL: https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/
// Difficulty: Medium | Language: java
// Runtime: 4 ms | Memory: 102.1 MB | Submitted: 2026-07-08

class Solution {
    public int minOperations(int[] nums, int x) {
        int max_len = -1 ;
        int total_sum = 0 ;
        int sum = 0 ;

        for(int i = 0 ; i < nums.length ; i++){
            total_sum+=nums[i];
        }

        int target = total_sum - x;
        if(target<0) return -1;
        if (target == 0) return nums.length;
        int s = 0 ;
        for(int e = 0 ; e < nums.length ; e++){
            sum+=nums[e];
            while(sum>target){
                sum-=nums[s];
                s++;
            }
            if (sum == target) {
                max_len = Math.max(max_len, e - s + 1);
            }
        }

        return max_len==-1 ? -1 : nums.length-max_len;
    }
}
