// LeetCode 1679. Max Number of K-Sum Pairs
// URL: https://leetcode.com/problems/max-number-of-k-sum-pairs/
// Difficulty: Medium | Language: java
// Runtime: 40 ms | Memory: 70.4 MB | Submitted: 2026-01-02

class Solution {
    public int maxOperations(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int ans = 0 ;
        for (int num : nums) {
            int complement = k - num;
            if (map.getOrDefault(complement, 0) > 0) {
                ans++;
                map.put(complement, map.get(complement) - 1);
            } else {
                map.put(num, map.getOrDefault(num, 0) + 1);
            }
        }

        return ans;
    }
}
