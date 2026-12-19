// LeetCode 1636. Sort Array by Increasing Frequency
// URL: https://leetcode.com/problems/sort-array-by-increasing-frequency/
// Difficulty: Easy | Language: java
// Runtime: 7 ms | Memory: 45.8 MB | Submitted: 2026-07-10

class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->{
            if(map.get(a)!=map.get(b)) return map.get(a)-map.get(b);
            else return b-a;
        });
        pq.addAll(map.keySet());
        int i = 0 ;
        while(pq.size()>0){
            int n = pq.remove();
            for(int j = 0 ; j < map.get(n) ; j++){
                nums[i++] = n ;
            }
        }
        return nums;
    }
}
