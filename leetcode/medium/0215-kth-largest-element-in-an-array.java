// LeetCode 215. Kth Largest Element in an Array
// URL: https://leetcode.com/problems/kth-largest-element-in-an-array/
// Difficulty: Medium | Language: java
// Runtime: 219 ms | Memory: 73.5 MB | Submitted: 2026-01-30

class Solution {
    public int findKthLargest(int[] nums, int k) {
        // PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b-a);
        TreeMap<Integer,Integer> map = new TreeMap<>(Collections.reverseOrder());
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        int i = 0;
        for(Map.Entry<Integer,Integer> mp : map.entrySet()){
            int g = mp.getKey();
            int v = mp.getValue();
            i+=v;
            if(i>=k) return g;
            // n+=v;
        }
        return 0;
    }
}
