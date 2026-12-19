// LeetCode 1980. Find Unique Binary String
// URL: https://leetcode.com/problems/find-unique-binary-string/
// Difficulty: Medium | Language: java
// Runtime: 5 ms | Memory: 43.4 MB | Submitted: 2026-03-08

class Solution {
    public String findDifferentBinaryString(String[] nums) {
        HashSet<String> set = new HashSet<>(Arrays.asList(nums));
        int n = nums.length;
        int r = 1<<(n);
        for(int i = 0 ; i < r ; i++){
            String str = Integer.toBinaryString(i);
            while(str.length()!=n) str="0"+str;
            if(!set.contains(str)) return str;
        }
        return "";
    }
}
