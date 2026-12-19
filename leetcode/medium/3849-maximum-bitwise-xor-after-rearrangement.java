// LeetCode 3849. Maximum Bitwise XOR After Rearrangement
// URL: https://leetcode.com/problems/maximum-bitwise-xor-after-rearrangement/
// Difficulty: Medium | Language: java
// Runtime: 72 ms | Memory: 56.2 MB | Submitted: 2026-02-22

class Solution {
    public String maximumXor(String s, String t) {
        StringBuilder sb = new StringBuilder();
        int cz = 0 ;
        int co = 0;
        for(Character i : t.toCharArray()){
            if(i=='0') cz++;
            else co++;
        }
        for(Character i : s.toCharArray()){
            if(i=='0'){
                if(co>0){
                    sb.append('1');
                    co--;
                }
                else{
                    sb.append('0');
                    cz--;
                }  
            }
            else{
                if(cz>0){
                    sb.append('1');
                    cz--;
                }
                else{
                    sb.append('0');
                    co--;
                }
            }
        }
        return sb.toString();
    }
}
