// LeetCode 448. Find All Numbers Disappeared in an Array
// URL: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
// Difficulty: Easy | Language: java
// Runtime: 26 ms | Memory: 75.5 MB | Submitted: 2026-01-04

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        List<Integer> arr = new ArrayList<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i = 1 ; i <= nums.length; i++){
            if(!map.containsKey(i)){
                arr.add(i);
            }
        }
        return arr;
    }
}
