// LeetCode 1071. Greatest Common Divisor of Strings
// URL: https://leetcode.com/problems/greatest-common-divisor-of-strings/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.7 MB | Submitted: 2026-01-30

class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if(!(str1+str2).equals(str2+str1)) return "";
        int l = gcd(str1.length(),str2.length());
        return str1.substring(0,l);
    }
    int gcd(int a,int b){
        return b==0 ? a : gcd(b,a%b);
    }
}
