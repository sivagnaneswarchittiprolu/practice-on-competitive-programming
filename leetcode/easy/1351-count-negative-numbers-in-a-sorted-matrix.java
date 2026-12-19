// LeetCode 1351. Count Negative Numbers in a Sorted Matrix
// URL: https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 46.9 MB | Submitted: 2025-12-28

class Solution {
    public int countNegatives(int[][] grid) {
        int count = 0 ;
        for(int i = 0 ; i < grid.length ; i++){
            for(int j = 0 ; j < grid[0].length ; j++){
                if(grid[i][j]<0){
                    count++;
                }
            }
        }
        return count;
    }
}
