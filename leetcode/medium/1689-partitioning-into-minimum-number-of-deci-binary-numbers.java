// LeetCode 1689. Partitioning Into Minimum Number Of Deci-Binary Numbers
// URL: https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/
// Difficulty: Medium | Language: java
// Runtime: 3 ms | Memory: 47.5 MB | Submitted: 2026-03-01

class Solution {
    public int minPartitions(String n) {
        int len = 10 ;
        while(len-->=0){
            String str = Integer.toString(len);
            if(n.contains(str)) return len;
        }
        return 0;
    }
}
