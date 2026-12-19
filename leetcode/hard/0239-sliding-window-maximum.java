// LeetCode 239. Sliding Window Maximum
// URL: https://leetcode.com/problems/sliding-window-maximum/
// Difficulty: Hard | Language: java
// Runtime: 491 ms | Memory: 152.7 MB | Submitted: 2026-06-04

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int arr[] = new int[n-k+1];
        TreeMap<Integer,Integer> map = new TreeMap<>();
        for(int i=0;i<k;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int s=0;
        arr[s] = map.lastKey();
        for(int i=k;i<nums.length;i++){
            s++;
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            map.put(nums[i-k],map.getOrDefault(nums[i-k],0)-1);
            if(map.get(nums[i-k])==0)map.remove(nums[i-k]);
            arr[s] = map.lastKey();
        }
        return arr;
    }
}
