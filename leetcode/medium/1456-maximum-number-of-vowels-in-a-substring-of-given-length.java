// LeetCode 1456. Maximum Number of Vowels in a Substring of Given Length
// URL: https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/
// Difficulty: Medium | Language: java
// Runtime: 35 ms | Memory: 46.6 MB | Submitted: 2026-01-31

class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        int max = 0 ;
        List<Character> li = new ArrayList<>();
        li.add('a');
        li.add('e');
        li.add('o');
        li.add('i');
        li.add('u');
        for(int i = 0 ; i < k ; i++){
            if(li.contains(s.charAt(i))) count++;
            max = count;
        }
        for(int i = k ; i < s.length(); i++){
            if(li.contains(s.charAt(i))) count++;
            if(li.contains(s.charAt(i-k))) count--;
            max = Math.max(max,count);
        }
        return max;
    }
}
