// LeetCode 3121. Count the Number of Special Characters II
// URL: https://leetcode.com/problems/count-the-number-of-special-characters-ii/
// Difficulty: Medium | Language: java
// Runtime: 65 ms | Memory: 49.9 MB | Submitted: 2026-05-27

class Solution {
    public int numberOfSpecialChars(String word) {
        int count = 0;
        Map<Character,Integer> map = new HashMap<>();
        int j = 0;
        for(char i : word.toCharArray()){
            if(i>='A' && i<='Z' && map.containsKey(i)) continue;
            map.put(i,j);
            j++;
        }
        for(char i : word.toCharArray()){
            if(i>='A' && i<='Z' && map.containsKey((char)(i+32))){
                if(map.get(i)>map.get((char)(i+32)) && map.get(i)!=-1){
                    count++;
                    map.put(i,-1);
                }
            }
        }
        return count;
    }
}
