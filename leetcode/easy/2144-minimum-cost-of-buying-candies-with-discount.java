// LeetCode 2144. Minimum Cost of Buying Candies With Discount
// URL: https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/
// Difficulty: Easy | Language: java
// Runtime: 6 ms | Memory: 44.8 MB | Submitted: 2026-06-01

class Solution {
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int sum=0;
        int n=cost.length;
        int j=0;
        for(int i=n-1;i>=0;i--){
            j++;
            if(j==3) {
                j=0;
                continue;
            }
            sum+=cost[i];
        }
        return sum;
    }
}
