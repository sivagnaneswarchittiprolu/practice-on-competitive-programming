// LeetCode 3300. Minimum Element After Replacement With Digit Sum
// URL: https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 44.6 MB | Submitted: 2026-05-29

class Solution {
    public int minElement(int[] nums) {
        int min = Integer.MAX_VALUE;
        for(int i : nums){
            int sum = 0 ;
            while(i>0){
                sum+=i%10;
                i = i/10;
            }
            min = Math.min(min,sum);
        }
        return min;
    }
}
