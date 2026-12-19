// LeetCode 2075. Decode the Slanted Ciphertext
// URL: https://leetcode.com/problems/decode-the-slanted-ciphertext/
// Difficulty: Medium | Language: java
// Runtime: 46 ms | Memory: 58.4 MB | Submitted: 2026-04-04

class Solution {
    public String decodeCiphertext(String encodedText, int rows) {
        int cols = encodedText.length()/rows;
        StringBuilder sb = new StringBuilder();
        int s = 0;
        for(int l = 0 ; l < cols ; l++){
            int i = 0 ;
            int j = l;
            while(i < rows && j < cols){
                sb.append(encodedText.charAt(i*cols+j));
                i++;
                j++;
            }
        }
        return sb.toString().replaceAll("\\s+$", "");
    }
}
