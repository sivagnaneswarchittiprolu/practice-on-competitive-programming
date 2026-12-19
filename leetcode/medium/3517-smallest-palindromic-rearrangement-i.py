# LeetCode 3517. Smallest Palindromic Rearrangement I
# URL: https://leetcode.com/problems/smallest-palindromic-rearrangement-i/
# Difficulty: Medium | Language: python3
# Runtime: 251 ms | Memory: 20.8 MB | Submitted: 2026-07-28

class Solution:
    def smallestPalindrome(self, s: str) -> str:
        c=[0]*26
        for i in s:
            c[ord(i)-97]+=1
        s1=""
        ch=""
        for i in range(0,26):
            if c[i]>0:
                if c[i]%2==0:
                    s1+=(chr(i+97)*(c[i]//2))
                else:
                    if ch=="":
                        ch=chr(i+97)
                        c[i]-=1
                        s1+=(chr(i+97)*(c[i]//2))
                    else:
                        c[i]-=1
                        s1+=(chr(i+97)*(c[i]//2))
        s2=s1[::-1]
        s1+=ch
        return s1+s2
