// LeetCode 3856. Trim Trailing Vowels
// URL: https://leetcode.com/problems/trim-trailing-vowels/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 44.7 MB | Submitted: 2026-03-01

class Solution {
    public String trimTrailingVowels(String s) {
        StringBuilder sb = new StringBuilder();
        List<Character> li = new ArrayList<>();
        li.add('a');
        li.add('e');
        li.add('i');
        li.add('o');
        li.add('u');
        int n = s.length();
        int last = n-1;
        while(last>=0 && li.contains(s.charAt(last))){
            last--;
        }
        return s.substring(0,last+1);
    }
}
