// LeetCode 14. Longest Common Prefix
// URL: https://leetcode.com/problems/longest-common-prefix/
// Difficulty: Easy | Language: java
// Runtime: 8 ms | Memory: 43.8 MB | Submitted: 2026-06-20

class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        String str = "";
        if(n==1) return strs[0];
        for(int i = 0 ; i < strs[0].length() ; i++){
            char ch = strs[0].charAt(i);
            boolean is = true;
            System.out.println(ch);
            for(int j = 0 ; j < strs.length ; j++){
                if(strs[j].length()<=i){
                    is = false;
                    continue;
                }
                if(ch==strs[j].charAt(i)){
                    continue;
                }
                is = false;
            }
            if(is) str+=ch;
            else break;
        }
        return str;
    }
}
