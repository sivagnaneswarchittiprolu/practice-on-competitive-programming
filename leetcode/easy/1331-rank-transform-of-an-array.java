// LeetCode 1331. Rank Transform of an Array
// URL: https://leetcode.com/problems/rank-transform-of-an-array/
// Difficulty: Easy | Language: java
// Runtime: 32 ms | Memory: 76.7 MB | Submitted: 2026-07-12

class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        int nums[] = new int[n];
        for(int i = 0 ; i < n ; i++){
            nums[i] = arr[i];
        }
        Arrays.sort(arr);
        Map<Integer,Integer> map = new HashMap<>();
        for(int i : arr){
            map.put(i,0);
        }
        int rank = 1 ;
        for(int i : arr){
            if(map.get(i)==0){
                map.put(i,rank);
                rank++;
            }
        }
        for(int i = 0 ; i < n ; i++){
            nums[i] = map.get(nums[i]);
        }
        return nums;
    }
}
