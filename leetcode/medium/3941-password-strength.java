// LeetCode 3941. Password Strength
// URL: https://leetcode.com/problems/password-strength/
// Difficulty: Medium | Language: java
// Runtime: 11 ms | Memory: 47.6 MB | Submitted: 2026-05-24

class Solution {
    public int passwordStrength(String password) {
        int count = 0;
        Set<Character> set = new HashSet<>();
        for(char i : password.toCharArray()){
            if(set.contains(i)) continue;
            if(i>='a' && i<='z') count++;
            else if(i>='A' && i<='Z') count+=2;
            else if(i>='0' && i<='9') count+=3;
            else count+=5;
            set.add(i);
        }
        return count;
    }
}
