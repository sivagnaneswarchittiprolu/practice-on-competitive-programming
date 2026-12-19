// LeetCode 140. Word Break II
// URL: https://leetcode.com/problems/word-break-ii/
// Difficulty: Hard | Language: java
// Runtime: 0 ms | Memory: 43 MB | Submitted: 2026-07-21

class Solution {
    List<String> ans;
    boolean vis[];
    StringBuilder sb;
    void dfs(String s,List<String> words){
        // if(>s.length()) return;
        if(s.length()==0){
            sb.setLength(sb.length()-1);
            ans.add(sb.toString());
            return;
        }
        for(int i = 0 ; i < words.size() ; i++){
            String str = words.get(i);
            if(str.length()>s.length()) continue;
            String cstr = s.substring(0,str.length());
            if(str.equals(cstr)){
                int len = sb.length();
                sb.append(str).append(" ");
                dfs(s.substring(str.length()),words);
                sb.setLength(len);
            }
        }
    }
    public List<String> wordBreak(String s, List<String> wordDict) {
        ans = new ArrayList<>();
        vis = new boolean[wordDict.size()];
        sb = new StringBuilder();
        dfs(s,wordDict);
        return ans;
    }
}
