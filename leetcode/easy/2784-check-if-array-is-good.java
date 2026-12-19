// LeetCode 2784. Check if Array is Good
// URL: https://leetcode.com/problems/check-if-array-is-good/
// Difficulty: Easy | Language: java
// Runtime: 10 ms | Memory: 45.2 MB | Submitted: 2026-05-14

class Solution {
    public boolean isGood(int[] nums) {
        int n = nums.length;
        if(n<2) return false;
        boolean crt = true;
        for(int i : nums){
            if(i>=n) return false;
        }
        for(int i : nums){
            i%=1000;
            if(i-1<n)nums[i-1]+=1000;
        }
        for(int i = 0 ; i < n -2 ; i++){
            if(nums[i]/1000>1) crt = false;
        }
       for(int i : nums)System.out.println(i);
        if(nums[n-2]/1000!=2) crt = false;
        return crt;
    }
}
