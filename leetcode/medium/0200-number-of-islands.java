// LeetCode 200. Number of Islands
// URL: https://leetcode.com/problems/number-of-islands/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 52.2 MB | Submitted: 2026-07-16

class Solution {
    int r,c;
    void dfs(char[][] grid,int i,int j){
        if(i<0 || i>=r || j<0 || j>=c || grid[i][j]=='0' || grid[i][j]=='2') return;
        grid[i][j] = '2';
        dfs(grid,i,j+1);
        dfs(grid,i+1,j);
        dfs(grid,i,j-1);
        dfs(grid,i-1,j);
    }
    public int numIslands(char[][] grid) {
        r = grid.length;
        c = grid[0].length;
        int count = 0 ;
        for(int i = 0 ; i < r ; i++){
            for(int j = 0 ; j < c ; j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }
}
