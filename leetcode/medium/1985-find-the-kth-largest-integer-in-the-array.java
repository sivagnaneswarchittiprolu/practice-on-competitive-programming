// LeetCode 1985. Find the Kth Largest Integer in the Array
// URL: https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/
// Difficulty: Medium | Language: java
// Runtime: 241 ms | Memory: 54.2 MB | Submitted: 2026-05-10

class Solution {
    public String kthLargestNumber(String[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums,(a,b)->{
            if(a.length()==b.length()) return a.compareTo(b);
            return a.length()-b.length();
        });
        for(String str: nums) System.out.println(str);
        return nums[n-k];
    }
}
