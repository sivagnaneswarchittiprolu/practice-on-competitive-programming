// LeetCode 560. Subarray Sum Equals K
// URL: https://leetcode.com/problems/subarray-sum-equals-k/
// Difficulty: Medium | Language: java
// Runtime: 26 ms | Memory: 48.9 MB | Submitted: 2026-07-08

class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Long,Integer> map = new HashMap<>();
        int count = 0;
        long sum = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            sum+=nums[i];
            if(sum==k) count++;
            if(map.containsKey(sum-k)){
                count+=map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
