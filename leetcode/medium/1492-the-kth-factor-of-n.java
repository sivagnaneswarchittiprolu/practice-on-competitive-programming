// LeetCode 1492. The kth Factor of n
// URL: https://leetcode.com/problems/the-kth-factor-of-n/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 42.6 MB | Submitted: 2026-02-10

class Solution {
    public int kthFactor(int n, int k) {
        List<Integer> li = new ArrayList<>();
        for(int i = 1 ; i <= n ; i++){
            if(n%i==0) li.add(i);
        }
        if(k>li.size()) return -1;
        return li.get(k-1);
    }
}
