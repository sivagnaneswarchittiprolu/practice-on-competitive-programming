// LeetCode 2016. Maximum Difference Between Increasing Elements
// URL: https://leetcode.com/problems/maximum-difference-between-increasing-elements/
// Difficulty: Easy | Language: java
// Runtime: 10 ms | Memory: 42.1 MB | Submitted: 2025-06-16

class Solution {
    public int maximumDifference(int[] nums) {
        int md=-1;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(i==j) continue;
                if(i>j) continue;
                int diff = nums[j]-nums[i];
                if(md < diff && diff>0){
                    md = nums[j]-nums[i];
                }
            }
        }
        return md;
    }
}
