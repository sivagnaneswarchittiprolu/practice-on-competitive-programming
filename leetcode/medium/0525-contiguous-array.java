// LeetCode 525. Contiguous Array
// URL: https://leetcode.com/problems/contiguous-array/
// Difficulty: Medium | Language: java
// Runtime: 32 ms | Memory: 65.7 MB | Submitted: 2026-07-08

class Solution {
    public int findMaxLength(int[] nums) {
        int k = 0 ;
        int max_len = 0 ;
        int sum = 0 ;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        for(int i = 0 ; i< nums.length ; i++){
            sum+= nums[i]==0 ? -1 : 1;
            int rem = sum-k;
            if(map.containsKey(rem)){
                max_len = Math.max(max_len,i-map.get(rem));
            }
            if(!map.containsKey(sum))map.put(sum,i);
        }
        return max_len;
    }
}
