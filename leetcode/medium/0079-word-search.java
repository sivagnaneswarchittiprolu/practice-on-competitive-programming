// LeetCode 79. Word Search
// URL: https://leetcode.com/problems/word-search/
// Difficulty: Medium | Language: java
// Runtime: 124 ms | Memory: 43.2 MB | Submitted: 2026-07-12

class Solution {
    boolean ans;
    int r , c ;
    private void dfs(char[][] board,int i,int j,String word,int idx){
    if(idx==word.length()) {
        ans = true;
        return;

    }
        if(i<0 || i>=r || j<0 || j>=c || board[i][j]!=word.charAt(idx)) return;
        // if(board[i][j]!='0') return;
        char temp = board[i][j];
        board[i][j] = '0';
        dfs(board,i,j+1,word,idx+1);
        dfs(board,i+1,j,word,idx+1);
        dfs(board,i,j-1,word,idx+1);
        dfs(board,i-1,j,word,idx+1);
        board[i][j] = temp;

    }
    public boolean exist(char[][] board, String word) {
        ans = false;
        r = board.length;
        c = board[0].length;
        for(int i = 0 ; i < board.length ; i++){
            for(int j = 0 ; j < board[i].length ; j++){
                if(board[i][j]==word.charAt(0)){
                    dfs(board,i,j,word,0);
                }
            }
        }
        return ans;
    }
}
