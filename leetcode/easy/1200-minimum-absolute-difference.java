// LeetCode 1200. Minimum Absolute Difference
// URL: https://leetcode.com/problems/minimum-absolute-difference/
// Difficulty: Easy | Language: java
// Runtime: 21 ms | Memory: 64 MB | Submitted: 2026-01-26

class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> li = new ArrayList<>();
        Arrays.sort(arr);
        int diff = Integer.MAX_VALUE;
        for(int i = 1 ; i < arr.length ; i++){
            diff = Math.min(diff,arr[i]-arr[i-1]);
        }
        for(int i = 1 ; i < arr.length ; i++){
            List<Integer> l = new ArrayList<>();
            if(diff==(arr[i]-arr[i-1])){
            l.add(arr[i-1]);
            l.add(arr[i]);
            li.add(l);
            }
        }
        return li;
    }
}
