// LeetCode 169. Majority Element
// URL: https://leetcode.com/problems/majority-element/
// Difficulty: Easy | Language: java
// Runtime: 16 ms | Memory: 52.6 MB | Submitted: 2026-03-18

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
            if(map.get(i)>(nums.length/2)) return i;
        }
        return -1;
    }
}
