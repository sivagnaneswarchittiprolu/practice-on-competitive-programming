// LeetCode 345. Reverse Vowels of a String
// URL: https://leetcode.com/problems/reverse-vowels-of-a-string/
// Difficulty: Easy | Language: java
// Runtime: 5 ms | Memory: 47.3 MB | Submitted: 2026-01-30

class Solution {
    public String reverseVowels(String s) {
        List<Character> li = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u' ||ch=='A' ||ch=='E' ||ch=='I' ||ch=='O' ||ch=='U'){
                li.add(ch);
            }
        }
        int n = li.size();
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u' ||ch=='A' ||ch=='E' ||ch=='I' ||ch=='O' ||ch=='U'){
                sb.append(li.get(n-1));
                n--;
            }
            else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
