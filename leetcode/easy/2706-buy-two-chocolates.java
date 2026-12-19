// LeetCode 2706. Buy Two Chocolates
// URL: https://leetcode.com/problems/buy-two-chocolates/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 46.3 MB | Submitted: 2026-07-02

class Solution {
    public int buyChoco(int[] prices, int money) {
        int fm = Integer.MAX_VALUE;
        int sm = Integer.MAX_VALUE;
        for(int i : prices){
            if(fm>i){
                sm = fm;
                fm = i;
            }else if(i<sm){
                sm = Math.min(sm,i);
            }
        }
        int sum = fm + sm;
        return sum>money ? money : money-sum;
    }
}
