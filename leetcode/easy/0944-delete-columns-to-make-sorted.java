// LeetCode 944. Delete Columns to Make Sorted
// URL: https://leetcode.com/problems/delete-columns-to-make-sorted/
// Difficulty: Easy | Language: java
// Runtime: 7 ms | Memory: 47.3 MB | Submitted: 2025-12-28

class Solution {
    public int minDeletionSize(String[] strs) {
        int n = strs.length;
        int count = 0 ;
        for(int j = 0 ; j < strs[0].length(); j++){
            for(int i = 1 ; i < strs.length ; i++){
                if(strs[i-1].charAt(j)>strs[i].charAt(j)){
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}
