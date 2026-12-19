// LeetCode 3803. Count Residue Prefixes
// URL: https://leetcode.com/problems/count-residue-prefixes/
// Difficulty: Easy | Language: java
// Runtime: 3 ms | Memory: 44 MB | Submitted: 2026-01-11

class Solution {
    public int residuePrefixes(String s) {
        Set<Character> li = new HashSet<>();
        int count = 0 ;
        int j = -1;
        for(char i:s.toCharArray()){
            j++;
            li.add(i);
            if(li.size()==(j+1)%3) count++;
        }
        return count;
    }
}
