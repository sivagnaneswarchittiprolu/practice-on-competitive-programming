// LeetCode 1306. Jump Game III
// URL: https://leetcode.com/problems/jump-game-iii/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 52.6 MB | Submitted: 2026-05-17

class Solution {
    public boolean canReach(int[] arr, int start) {
        if(start>=arr.length || start<0) return false;
        if(arr[start]==-1) return false;
        if(arr[start]==0) return true;
        int jump = arr[start];
        arr[start] = -1;
        return canReach(arr,start+jump) || canReach(arr,start-jump);
    }
}
