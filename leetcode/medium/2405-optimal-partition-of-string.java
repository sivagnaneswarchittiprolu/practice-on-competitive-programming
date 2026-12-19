// LeetCode 2405. Optimal Partition of String
// URL: https://leetcode.com/problems/optimal-partition-of-string/
// Difficulty: Medium | Language: java
// Runtime: 27 ms | Memory: 46.3 MB | Submitted: 2026-02-10

class Solution {
    public int partitionString(String s) {
        int count = 0;
        // Map<Character,Integer> map = new HashMap<>();
        List<Character> li = new ArrayList<>();
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(li.contains(ch)){
                count++;
                li.clear();
            }
            li.add(ch);
        }
        return count+1;
    }
}
