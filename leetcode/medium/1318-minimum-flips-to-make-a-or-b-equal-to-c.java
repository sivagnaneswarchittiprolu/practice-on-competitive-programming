// LeetCode 1318. Minimum Flips to Make a OR b Equal to c
// URL: https://leetcode.com/problems/minimum-flips-to-make-a-or-b-equal-to-c/
// Difficulty: Medium | Language: java
// Runtime: 14 ms | Memory: 43.1 MB | Submitted: 2026-03-02

class Solution {
    public int minFlips(int a, int b, int c) {
        int count = 0 ;
        for(int i = 0 ; i < 31 ; i++){
            int bita = (a & (1<<i)) !=0 ? 1 : 0;
            int bitb = (b & (1<<i)) !=0 ? 1 : 0;
            int bitc = (c & (1<<i)) !=0 ? 1 : 0;
            System.out.println(bita+" "+bitb+" "+bitc);
            if(bitc==0){
                if(bita == 1 && bitb==1) count+=2;
                else if(bita==1 || bitb==1) count++;
            }
            else{
                if(bita == 0 && bitb==0) count++;
            }
        }
        return count;
    }
}
