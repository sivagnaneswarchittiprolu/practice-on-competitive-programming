// LeetCode 3940. Limit Occurrences in Sorted Array
// URL: https://leetcode.com/problems/limit-occurrences-in-sorted-array/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 46.8 MB | Submitted: 2026-05-24

class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        int count = 1 ;
        List<Integer> li = new ArrayList<>();
        for(int i = 0 ; i < nums.length - 1 ; i++){
            if(nums[i]==nums[i+1]){
                count++;
            }
            else{
                if(count>=k){
                    for(int j = 0 ; j < k ; j++) li.add(nums[i]);
                }
                else for(int j = 0 ; j < count ; j++) li.add(nums[i]);
                count = 1;
            }
        }
        for(int i = 0 ; i < Math.min(count,k); i++){
            li.add(nums[nums.length-1]);
        }
        int arr[] = new int[li.size()];
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = li.get(i);
        }
        return arr;
    }
}
