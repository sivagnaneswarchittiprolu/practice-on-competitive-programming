// LeetCode 3945. Digit Frequency Score
// URL: https://leetcode.com/problems/digit-frequency-score/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 42.5 MB | Submitted: 2026-05-31

class Solution {
    public int digitFrequencyScore(int n) {
        int freq[] = new int[10];
        while(n>0){
            freq[n%10]++;
            n=n/10;
        }
        int sum=0;
        for(int i=0;i<10;i++){
            sum+=i*freq[i];
        }
        return sum;
    }
}
