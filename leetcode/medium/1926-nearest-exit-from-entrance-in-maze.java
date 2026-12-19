// LeetCode 1926. Nearest Exit from Entrance in Maze
// URL: https://leetcode.com/problems/nearest-exit-from-entrance-in-maze/
// Difficulty: Medium | Language: java
// Runtime: 4 ms | Memory: 47.7 MB | Submitted: 2026-12-09

class Solution {
    class Pair{
        int x,y;
        Pair(int x,int y){
            this.x = x;
            this.y = y;
        }
    }
    public int nearestExit(char[][] maze, int[] entrance) {
        int r = maze.length;
        int c = maze[0].length;
        Queue<Pair> q = new LinkedList<>();
        int x4[] = {-1,0,1,0};
        int y4[] = {0,1,0,-1};
        int steps = 0;
        q.add(new Pair(entrance[0],entrance[1]));
        maze[entrance[0]][entrance[1]] = '+';
        while(!q.isEmpty()){
            int qs = q.size();
            for(int i = 0 ; i < qs ; i++){
                Pair p = q.remove();
                int x = p.x;
                int y = p.y;
                if((x==0 || y==0 || x==r-1 || y==c-1) && (x!=entrance[0] || y!=entrance[1])) {
                    return steps;
                }
                for(int k = 0 ; k < 4 ; k++){
                    int nx = x4[k]+x;
                    int ny = y4[k]+y;
                    if(nx>=0 && ny>=0 && nx<r && ny< c && maze[nx][ny]=='.'){
                        maze[nx][ny] = '+';
                        q.add(new Pair(nx,ny));
                    }
                }
            }
            steps++;
        }
        return  -1;
    }
}
