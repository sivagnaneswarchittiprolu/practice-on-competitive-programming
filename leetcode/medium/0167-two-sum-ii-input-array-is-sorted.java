// LeetCode 167. Two Sum II - Input Array Is Sorted
// URL: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
// Difficulty: Medium | Language: java
// Runtime: 2 ms | Memory: 48.3 MB | Submitted: 2026-07-07

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0 ;
        int j = numbers.length-1;
        while(i<=j){
            int sum = numbers[i]+numbers[j];
            if(sum==target){
                return new int[]{i+1,j+1};
            }
            else if(target<sum){
                j--;
            }
            else{
                i++;
            }
        }
        return new int[]{-1,-1};
    }
}
