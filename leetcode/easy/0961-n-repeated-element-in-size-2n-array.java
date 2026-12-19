// LeetCode 961. N-Repeated Element in Size 2N Array
// URL: https://leetcode.com/problems/n-repeated-element-in-size-2n-array/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 47.8 MB | Submitted: 2026-01-02

class Solution {
    public int repeatedNTimes(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            if(map.containsKey(i)) return i;
            map.put(i,map.getOrDefault(i,0)+1);
        }
        // for(Map.Entry<Integer,Integer> mp : map.entrySet()){
        //     int k = mp.getKey();
        //     int v = mp.getValue();
        //     if(v>=2){
        //         return k;
        //     }
        // }
        return -1;
    }
}
