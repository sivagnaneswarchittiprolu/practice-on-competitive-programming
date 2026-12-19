// LeetCode 3737. Count Subarrays With Majority Element I
// URL: https://leetcode.com/problems/count-subarrays-with-majority-element-i/
// Difficulty: Medium | Language: java
// Runtime: 1446 ms | Memory: 47.1 MB | Submitted: 2026-06-25

class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int count = 0;
        for(int i = 0 ; i < nums.length ; i++){
            Map<Integer,Integer> map = new HashMap<>();
            for(int j = i ; j < nums.length ; j++){
                map.put(nums[j],map.getOrDefault(nums[j],0)+1);
                int len = j-i+1;
                if(map.containsKey(target) && map.get(target)>len/2) count++;
            }
        }

        return count;
    }
}
