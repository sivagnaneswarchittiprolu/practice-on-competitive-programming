// LeetCode 3847. Find the Score Difference in a Game
// URL: https://leetcode.com/problems/find-the-score-difference-in-a-game/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 47.3 MB | Submitted: 2026-02-22

class Solution {
    public int scoreDifference(int[] nums) {
        int c1 = 0;
        int c2 = 0;
        boolean p1 = true;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i]%2==1){
                p1 = !p1;
            }
            if((i+1)%6==0) p1 = !p1;
            if(p1){
                c1+=nums[i];
            }
            else{
                c2+=nums[i];
            }
        }
        return c1-c2;
    }
}
