// LeetCode 443. String Compression
// URL: https://leetcode.com/problems/string-compression/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 45.5 MB | Submitted: 2026-01-31

class Solution {
    public int compress(char[] chars) {
        int write = 0;
        int read = 0; 
        
        while (read < chars.length) {
            char currentChar = chars[read];
            int count = 0;
            
            while (read < chars.length && chars[read] == currentChar) {
                read++;
                count++;
            }
            
            chars[write++] = currentChar;
            
            if (count > 1) {
                for (char c : String.valueOf(count).toCharArray()) {
                    chars[write++] = c;
                }
            }
        }
        
        return write;
    }
}
