// LeetCode 27. Remove Element
// URL: https://leetcode.com/problems/remove-element/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 42 MB | Submitted: 2024-08-20

class Solution {
    public int removeElement(int[] nums, int val) {
        int j=0;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] != val){
                nums[j] = nums[i];
                j++;
            }
        }
        return j;
    }
}
