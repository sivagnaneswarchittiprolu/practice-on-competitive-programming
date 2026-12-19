// LeetCode 2149. Rearrange Array Elements by Sign
// URL: https://leetcode.com/problems/rearrange-array-elements-by-sign/
// Difficulty: Medium | Language: java
// Runtime: 2399 ms | Memory: 173.4 MB | Submitted: 2026-05-13

class Solution {
    public int[] rearrangeArray(int[] nums) {
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();
        for(int i : nums){
            if(i>=0) pos.add(i);
            else neg.add(i);
        }
        for(int i = 0 ; i < nums.length ; i++){
            if(i%2==0) nums[i] = pos.remove(0);
            else nums[i] = neg.remove(0);
        }
        return nums;
    }
}
