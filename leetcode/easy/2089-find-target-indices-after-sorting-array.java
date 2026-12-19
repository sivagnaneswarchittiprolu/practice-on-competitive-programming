// LeetCode 2089. Find Target Indices After Sorting Array
// URL: https://leetcode.com/problems/find-target-indices-after-sorting-array/
// Difficulty: Easy | Language: java
// Runtime: 5 ms | Memory: 44.7 MB | Submitted: 2026-10-19

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        List<Integer> ans = new ArrayList<>();
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i]==target) ans.add(i);
        }
        return ans;
    }
}
