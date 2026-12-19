// LeetCode 980. Unique Paths III
// URL: https://leetcode.com/problems/unique-paths-iii/
// Difficulty: Hard | Language: java
// Runtime: 0 ms | Memory: 42.3 MB | Submitted: 2026-07-20

class Solution {
    int n;
    int r,c;
    void dfs(int[][] grid,int i,int j,int count){
        if(i<0 || i>=r || j<0 || j>=c || grid[i][j]==-1) return;
        if(count!=0 && grid[i][j]==2) {
            // System.out.println("True");
            return;
        }
        if(count==0 && grid[i][j]==2){
            // System.out.println(i+" "+j+" "+count+" True");
            n++;
            return;
        }
        // System.out.println(i+" "+j+" "+count);
        grid[i][j]=-1;
        count--;
        dfs(grid,i,j+1,count);
        dfs(grid,i+1,j,count);
        dfs(grid,i,j-1,count);
        dfs(grid,i-1,j,count);
        count++;
        grid[i][j] = 0;

    }
    public int uniquePathsIII(int[][] grid) {
        int count =0 ;
        n = 0 ;
        r = grid.length;
        c = grid[0].length;
        // grid
        for(int i = 0 ; i < r ; i++){
            for(int j = 0 ; j < c ; j++){
                if(grid[i][j]==0){
                    count++;
                }
            }
        }
        for(int i = 0 ; i < r ; i++){
            for(int j = 0 ; j < c ; j++){
                if(grid[i][j]==1){
                    dfs(grid,i,j,count+1);
                }
            }
        }
        return n;
    }
}
