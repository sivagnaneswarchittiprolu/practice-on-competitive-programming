// LeetCode 1461. Check If a String Contains All Binary Codes of Size K
// URL: https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/
// Difficulty: Medium | Language: java
// Runtime: 268 ms | Memory: 130.1 MB | Submitted: 2026-02-23

class Solution {
    public boolean hasAllCodes(String s, int k) {
        int n = s.length();
        if(n<k) return false;
        Set<String> li = new HashSet<>();
        for(int i = 0 ; i < n-k+1 ; i++){
            String str = s.substring(i,i+k);
            if(!li.contains(str)) li.add(str);
        }
        System.out.println(li);
        return li.size()>=Math.pow(2,k);
    }
}
