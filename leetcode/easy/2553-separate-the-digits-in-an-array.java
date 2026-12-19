// LeetCode 2553. Separate the Digits in an Array
// URL: https://leetcode.com/problems/separate-the-digits-in-an-array/
// Difficulty: Easy | Language: java
// Runtime: 6 ms | Memory: 47.2 MB | Submitted: 2026-05-11

class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> li = new ArrayList<>();
        for(int i : nums){
        List<Integer> list = new ArrayList<>();
            while(i>0){
                list.add(i%10);
                i = i/10;
            }
            Collections.reverse(list);
            li.addAll(list);
        }
        int arr[] = new int[li.size()];
        for(int i = 0 ; i < li.size() ; i++){
            arr[i] = li.get(i);
        }
        return arr;
    }
}
