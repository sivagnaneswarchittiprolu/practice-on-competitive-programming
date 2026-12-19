// LeetCode 974. Subarray Sums Divisible by K
// URL: https://leetcode.com/problems/subarray-sums-divisible-by-k/
// Difficulty: Medium | Language: java
// Runtime: 25 ms | Memory: 51.3 MB | Submitted: 2026-07-08

class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int sum = 0 ;
        int count = 0 ;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i = 0 ; i < nums.length ; i++){
            sum+=nums[i];
            int curr_sum = (sum%k+k)%k;
            if(map.containsKey(curr_sum)){
                count+=map.get(curr_sum);
            }
            map.put(curr_sum,map.getOrDefault(curr_sum,0)+1);
        }
        return count;
    }
}
