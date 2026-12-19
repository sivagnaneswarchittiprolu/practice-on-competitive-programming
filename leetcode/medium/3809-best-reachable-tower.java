// LeetCode 3809. Best Reachable Tower
// URL: https://leetcode.com/problems/best-reachable-tower/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 219.3 MB | Submitted: 2026-01-17

class Solution {
    public int[] bestTower(int[][] towers, int[] center, int radius) {
        int cx = center[0];
        int cy = center[1];
        int bq = -1;
        int bc[] = {-1,-1};
        for(int[] i:towers){
            int x = i[0],y=i[1],q=i[2];
            int dist = Math.abs(x-cx)+Math.abs(y-cy);
            if(dist<=radius){
                if(q>bq){
                    bq = q;
                    bc[0]=x;
                    bc[1]=y;
                }
                else if(q==bq){
                   if(bc[0]==-1&&bc[1]==-1
                      ||x<bc[0]
                      ||(x==bc[0] && y<bc[1])){
                       bc[0]=x;
                       bc[1]=y;
                   } 
                }
            }
        }
        return bc;
    }
}
