// LeetCode 3795. Minimum Subarray Length With Distinct Sum At Least K
// URL: https://leetcode.com/problems/minimum-subarray-length-with-distinct-sum-at-least-k/
// Difficulty: Medium | Language: java
// Runtime: 143 ms | Memory: 169.1 MB | Submitted: 2026-01-03

class Solution {
    public int minLength(int[] nums, int k) {
        int n = nums.length;
        int s = 0 ;
        long cs=0;
        int min = Integer.MAX_VALUE;
        Map<Integer,Integer> map = new HashMap<>();
        for(int e = 0 ; e < n ; e++){
            map.put(nums[e],map.getOrDefault(nums[e],0)+1);
            if(map.get(nums[e])==1) cs+=nums[e];
            while(cs>=k){
                min = Math.min(min,e-s+1);
                map.put(nums[s],map.getOrDefault(nums[s],0)-1);
                if(map.get(nums[s])==0) cs-=nums[s];
                s++;
            }
        }
        if(min==Integer.MAX_VALUE) return -1;
        return min;
    }
}
