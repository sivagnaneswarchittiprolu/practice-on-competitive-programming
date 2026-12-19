// LeetCode 229. Majority Element II
// URL: https://leetcode.com/problems/majority-element-ii/
// Difficulty: Medium | Language: java
// Runtime: 18 ms | Memory: 52.4 MB | Submitted: 2026-05-11

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
            if(map.get(i)>n/3 && !ans.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}
