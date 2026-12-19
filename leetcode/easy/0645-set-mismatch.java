// LeetCode 645. Set Mismatch
// URL: https://leetcode.com/problems/set-mismatch/
// Difficulty: Easy | Language: java
// Runtime: 20 ms | Memory: 47.8 MB | Submitted: 2026-01-04

class Solution {
    public int[] findErrorNums(int[] nums) {
        int arr[] = new int[2];
        Map<Integer,Integer> map = new HashMap<>();
        for(int i :nums){
            map.put(i,map.getOrDefault(i,0)+1);
            if(map.get(i)==2){
                arr[0]=i;
            }
        }
        for(int i = 0 ; i < nums.length ; i++){
            if(!map.containsKey(i+1)) arr[1] = i+1;
        }
        return arr;
    }
}
