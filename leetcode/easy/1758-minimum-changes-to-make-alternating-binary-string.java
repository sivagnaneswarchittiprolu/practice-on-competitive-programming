// LeetCode 1758. Minimum Changes To Make Alternating Binary String
// URL: https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/
// Difficulty: Easy | Language: java
// Runtime: 6 ms | Memory: 43.9 MB | Submitted: 2026-03-05

class Solution {
    public int minOperations(String s) {
        int start0 = 0; // pattern 010101
        int start1 = 0; // pattern 101010
        
        for(int i = 0; i < s.length(); i++){
            
            if(i % 2 == 0){
                if(s.charAt(i) != '0') start0++;
                if(s.charAt(i) != '1') start1++;
            }
            else{
                if(s.charAt(i) != '1') start0++;
                if(s.charAt(i) != '0') start1++;
            }
        }
        
        return Math.min(start0, start1);
    }
}
