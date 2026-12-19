// LeetCode 3838. Weighted Word Mapping
// URL: https://leetcode.com/problems/weighted-word-mapping/
// Difficulty: Easy | Language: java
// Runtime: 2 ms | Memory: 46.5 MB | Submitted: 2026-06-13

class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < words.length ; i++){
            int sum = 0;
            for(int j = 0 ; j < words[i].length() ; j++){
                char ch = words[i].charAt(j);
                sum += weights[ch-'a'];
            }
            sum %= 26;
            sum = 25 - sum;
            sb.append((char)(sum+'a'));
        }
        return sb.toString();
    }
}
