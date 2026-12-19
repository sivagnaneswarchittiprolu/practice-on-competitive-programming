// LeetCode 1295. Find Numbers with Even Number of Digits
// URL: https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.5 MB | Submitted: 2025-08-21

class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        for(int i = 0 ; i < nums.length; i++){
            int a = 0;
            int b = nums[i];
            while(b>0){
                b = b/10;
                a++;
            }
            if(a%2==0){
                count++;
            }
        }
        return count;
    }
}
