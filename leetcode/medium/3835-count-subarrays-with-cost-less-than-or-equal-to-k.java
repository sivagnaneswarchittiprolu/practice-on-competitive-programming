// LeetCode 3835. Count Subarrays With Cost Less Than or Equal to K
// URL: https://leetcode.com/problems/count-subarrays-with-cost-less-than-or-equal-to-k/
// Difficulty: Medium | Language: java
// Runtime: 53 ms | Memory: 134.6 MB | Submitted: 2026-02-08

class Solution {
    public long countSubarrays(int[] nums, long k) {
        Deque<Integer> min = new ArrayDeque<>();
        Deque<Integer> max = new ArrayDeque<>();
        long count = 0;
        int l = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            while(!max.isEmpty() && nums[max.peekLast()] <= nums[i]){
                max.pollLast();
            }
            max.addLast(i);
            while(!min.isEmpty() && nums[min.peekLast()] >= nums[i]){
                min.pollLast();
            }
            min.addLast(i);

            while(((long)nums[max.peekFirst()] - (long)nums[min.peekFirst()]) * (i-l+1)>k){
                if(max.peekFirst()==l) max.pollFirst();
                if(min.peekFirst()==l) min.pollFirst();
                l++;
            }
            count+=(i-l+1);
        }
        return count;
    }
}
