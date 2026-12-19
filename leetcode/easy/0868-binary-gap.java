// LeetCode 868. Binary Gap
// URL: https://leetcode.com/problems/binary-gap/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 42.2 MB | Submitted: 2026-02-22

class Solution {
    public int binaryGap(int n) {
        int max = 0 ;
        int dist = -1 ;
        for(int i = 0 ; i < 31 ; i++){
            if((n&(1<<i))!=0){
                if(dist==-1){
                    dist = i; 
                    continue;
                }
                // System.out.println(dist-i);
                max = Math.max(max,i-dist);
                dist = i;

            }
        }
        return max;
    }
}
