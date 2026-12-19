// LeetCode 3974. Maximum Total Sum of K Selected Elements
// URL: https://leetcode.com/problems/maximum-total-sum-of-k-selected-elements/
// Difficulty: Medium | Language: java
// Runtime: 226 ms | Memory: 167.3 MB | Submitted: 2026-06-28

class Solution {
    public long maxSum(int[] nums, int k, int mul) {
        long sum = 0 ;
        PriorityQueue<Integer> q = new PriorityQueue<>((a,b)->{return b-a;});
        for(int i : nums) q.add(i);
        while(k>0){
            long n = q.remove();
            long o1 = n * mul;
            long o2 = n;
            
            sum += Math.max(o1, o2);
            mul--;
            k--;
        }
        return sum;
    }
}
