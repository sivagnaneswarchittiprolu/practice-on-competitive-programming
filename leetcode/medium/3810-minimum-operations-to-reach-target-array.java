// LeetCode 3810. Minimum Operations to Reach Target Array
// URL: https://leetcode.com/problems/minimum-operations-to-reach-target-array/
// Difficulty: Medium | Language: java
// Runtime: 24 ms | Memory: 123.3 MB | Submitted: 2026-01-17

class Solution {
    public int minOperations(int[] nums, int[] target) {
        Set<Integer> set = new HashSet<>();
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i]!=target[i]) set.add(nums[i]);
        }
        return set.size();
    }
}
