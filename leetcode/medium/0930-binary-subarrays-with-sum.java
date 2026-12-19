// LeetCode 930. Binary Subarrays With Sum
// URL: https://leetcode.com/problems/binary-subarrays-with-sum/
// Difficulty: Medium | Language: java
// Runtime: 23 ms | Memory: 52.6 MB | Submitted: 2026-07-08

class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int count = 0 ;
        int sum = 0 ;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i = 0 ; i < nums.length ; i++){
            sum+=nums[i];
            int rem = sum-goal;
            if(map.containsKey(rem)){
                count+=map.get(rem);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
