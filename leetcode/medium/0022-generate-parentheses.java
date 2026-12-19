// LeetCode 22. Generate Parentheses
// URL: https://leetcode.com/problems/generate-parentheses/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 43.9 MB | Submitted: 2026-07-16

class Solution {
    List<String> ans;
    StringBuilder sb;
    void dfs(int i,int j,char c){
        if(i<0 || j < 0 || i>j) return;
        if(c=='('){
            i--;
        }else{
            j--;
        }
        int len = sb.length();
        sb.append(c);
        if(i==0 && j==0){
            ans.add(sb.toString());
        }
        else{
            dfs(i,j,'(');
            dfs(i,j,')');
        }
        sb.setLength(len);
    }
    public List<String> generateParenthesis(int n) {
        ans = new ArrayList<>();
        sb = new StringBuilder();
        // sb.append('(');
        dfs(n,n,'(');
        return ans;
    }
}
