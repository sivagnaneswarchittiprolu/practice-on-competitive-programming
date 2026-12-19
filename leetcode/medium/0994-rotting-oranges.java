// LeetCode 994. Rotting Oranges
// URL: https://leetcode.com/problems/rotting-oranges/
// Difficulty: Medium | Language: java
// Runtime: 2 ms | Memory: 44.4 MB | Submitted: 2026-07-16

class Solution {
    class pair{
        int x,y;
        pair(int x,int y){
            this.x = x;
            this.y = y;
        }
    }
    public int orangesRotting(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;
        Queue<pair> q = new LinkedList<>();
        int ans = 0;
        int fresh = 0;
        for(int i = 0 ; i < grid.length ; i++){
            for(int j = 0 ; j < grid[0].length ; j++){
                if(grid[i][j]==2){
                    q.add(new pair(i,j));
                }
                else if(grid[i][j]==1)fresh++;
            }
        }
        int x4[] = {0,1,0,-1};
        int y4[] = {1,0,-1,0};
        while(!q.isEmpty() & fresh>0){
            int qs = q.size();
            for(int i = 0 ; i < qs ; i++){
                pair p = q.remove();
                int x = p.x;
                int y = p.y;
                for(int k = 0 ; k < 4 ; k++){
                    int nx = x+x4[k];
                    int ny = y+y4[k];
                    if(nx>=0 && nx<r && ny>=0 && ny<c && grid[nx][ny]==1){
                        grid[nx][ny] = 2;
                        fresh--;
                        q.add(new pair(nx,ny));
                    }
                }
            }
            ans++;
        }
        return fresh==0 ? ans : -1;
    }
}
