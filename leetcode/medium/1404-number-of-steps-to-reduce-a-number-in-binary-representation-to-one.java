// LeetCode 1404. Number of Steps to Reduce a Number in Binary Representation to One
// URL: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 42.6 MB | Submitted: 2026-02-26

class Solution {
    public int numSteps(String s) {
        int n = s.length();
        int carry = 0;
        int count = 0;
        for(int i = n-1 ; i >= 1 ; i--){
            int bit = s.charAt(i) - '0';
            int val = (bit+carry)%2;
            carry = (carry+bit)/2;
            if(val==1){
                carry = 1;
                count+=2;
            }
            else{
                count++;
            }
        }
            if(carry!=0) count++;
            return count;
    }
}
