// LeetCode 3751. Total Waviness of Numbers in Range I
// URL: https://leetcode.com/problems/total-waviness-of-numbers-in-range-i/
// Difficulty: Medium | Language: java
// Runtime: 27 ms | Memory: 46.5 MB | Submitted: 2026-06-04

class Solution {
    public int totalWaviness(int num1, int num2) {
        int count=0;
        for(int i=num1;i<=num2;i++){
            String num = String.valueOf(i);
            int cnt=0;
            if(num.length()<=2) continue;
            for(int j=1;j<num.length()-1;j++){
                int a = num.charAt(j-1) ;
                int b = num.charAt(j);
                int c = num.charAt(j+1);
                if((b>a && b> c) || (b<a && b<c)) cnt++;
            }
            count+=cnt;
        }
        return count;
    }
}
