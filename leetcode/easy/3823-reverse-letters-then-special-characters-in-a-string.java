// LeetCode 3823. Reverse Letters Then Special Characters in a String
// URL: https://leetcode.com/problems/reverse-letters-then-special-characters-in-a-string/
// Difficulty: Easy | Language: java
// Runtime: 9 ms | Memory: 47.1 MB | Submitted: 2026-01-31

class Solution {
    public String reverseByType(String s) {
        List<Character> li1 = new ArrayList<>();
        List<Character> li2 = new ArrayList<>();
        String str = "";
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch>='a' && ch<='z') li1.add(ch);
            else li2.add(ch);
        }
        Collections.reverse(li1);
        Collections.reverse(li2);
        // System.out.print(li1+" "+li2);
        int l = 0 , k = 0 ;
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(li1.contains(ch)){
                char c = li1.get(l++);
                str += c;
            }
            else{
                char c = li2.get(k++);
                str += c;
            }
        }
        return str;
    }
}
