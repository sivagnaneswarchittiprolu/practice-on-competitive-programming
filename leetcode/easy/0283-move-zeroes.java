// LeetCode 283. Move Zeroes
// URL: https://leetcode.com/problems/move-zeroes/
// Difficulty: Easy | Language: java
// Runtime: 6 ms | Memory: 48.1 MB | Submitted: 2026-01-02

class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        List<Integer> li = new ArrayList<>();
        for(int i = 0 ; i < nums.length;i++){
            if(nums[i]!=0) li.add(nums[i]);
        }
        for(int i = 0 ; i < nums.length;i++){
            if(i<li.size()){
                nums[i]=li.get(i);
                continue;
            }
            nums[i]=0;
        }
        
    }
}
