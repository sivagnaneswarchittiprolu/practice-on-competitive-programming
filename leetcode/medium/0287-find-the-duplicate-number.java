// LeetCode 287. Find the Duplicate Number
// URL: https://leetcode.com/problems/find-the-duplicate-number/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 83.2 MB | Submitted: 2026-03-02

class Solution {
    public int findDuplicate(int[] nums) {
        int m = 1000000;
        int ans = -1;
        for(int i : nums){
            nums[(i%m)-1] += m;
        }
        // for(int i : nums) System.out.println(i);
        for(int i = 0 ; i < nums.length ; i++){
            if((nums[i]/m)>1) return i+1;
        }
        return ans;
    }
}
