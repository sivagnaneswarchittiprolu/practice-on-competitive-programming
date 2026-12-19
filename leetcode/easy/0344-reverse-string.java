// LeetCode 344. Reverse String
// URL: https://leetcode.com/problems/reverse-string/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 49 MB | Submitted: 2026-07-09

class Solution {
    void reverse(char[] arr, int l, int r){
        if(l>r) return;
        char temp = arr[l];
        arr[l]= arr[r];
        arr[r] = temp;
        reverse(arr,l+1,r-1);
    }
    public void reverseString(char[] s) {
        reverse(s,0,s.length-1);
    }
}
