// LeetCode 151. Reverse Words in a String
// URL: https://leetcode.com/problems/reverse-words-in-a-string/
// Difficulty: Medium | Language: java
// Runtime: 11 ms | Memory: 47.3 MB | Submitted: 2026-05-18

class Solution {
    public String reverseWords(String s) {
        String str = "";
        int i = 0 , j = 0 ;
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        while( j<n){
            if(s.charAt(j)!=' '){
               sb.append(s.charAt(j));
            }
            else{
                String str1 = sb.toString();
                if(str1.length()>0 && !str1.equals(" ")) str=str1+" "+str;
                sb.setLength(0);
            }
            j++;
        }
        if(s.charAt(n-1)!=' ') str = sb.toString()+" "+str;
        return str.substring(0,str.length()-1);
    }
}
