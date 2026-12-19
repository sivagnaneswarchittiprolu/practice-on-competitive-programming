// LeetCode 2295. Replace Elements in an Array
// URL: https://leetcode.com/problems/replace-elements-in-an-array/
// Difficulty: Medium | Language: java
// Runtime: 45 ms | Memory: 142.9 MB | Submitted: 2026-12-10

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i],i);
        }
        for(int arr[] : operations){
            int oldk = arr[0];
            int newk = arr[1];
            int idx = map.remove(oldk);
            map.put(newk,idx);
            nums[idx] = newk;
        }
        return nums;
    }
}
