// LeetCode 1833. Maximum Ice Cream Bars
// URL: https://leetcode.com/problems/maximum-ice-cream-bars/
// Difficulty: Medium | Language: java
// Runtime: 4 ms | Memory: 83.2 MB | Submitted: 2026-06-21

class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int max = 0 ;
        for(int i : costs){
            max = Math.max(i,max);
        }
        int arr[] = new int[max+1];
        for(int i : costs){
            arr[i]++;
        }
        int ans = 0;
        for (int price = 1; price <= max; price++) {
            if (arr[price] == 0) {
                continue;
            }

            int canBuy = Math.min(arr[price], coins / price);

            ans += canBuy;
            coins -= canBuy * price;

            if (coins < price) {
                break;
            }
        }
        return ans;
    }
}
