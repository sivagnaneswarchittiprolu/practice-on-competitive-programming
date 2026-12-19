// LeetCode 128. Longest Consecutive Sequence
// URL: https://leetcode.com/problems/longest-consecutive-sequence/
// Difficulty: Medium | Language: java
// Runtime: 35 ms | Memory: 96 MB | Submitted: 2026-05-13

class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        Set<Integer> set = new HashSet<>();
        int max = 1;
        for(int i : nums){
            set.add(i);
        }
        for(int i : set){
            if(!set.contains(i-1)){
                int count = 1;
                int x = i;
                while(set.contains(x+1)){
                    x++;
                    count++;
                }
                max = Math.max(count,max);
            }
        }
        return max;
    }
}
