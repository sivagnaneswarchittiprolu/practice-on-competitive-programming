// LeetCode 1863. Sum of All Subset XOR Totals
// URL: https://leetcode.com/problems/sum-of-all-subset-xor-totals/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.6 MB | Submitted: 2026-07-09

class Solution {
    int sum;
    private void dfs(int nums[],int index,int xor){
        if(index==nums.length){
            sum+=xor;
            return;
        }
        dfs(nums,index+1,xor);
        xor^=nums[index];
        dfs(nums,index+1,xor);
    }
    public int subsetXORSum(int[] nums) {
        sum = 0 ;
        dfs(nums,0,0);
        return sum;
    }
}
