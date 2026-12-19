// LeetCode 77. Combinations
// URL: https://leetcode.com/problems/combinations/
// Difficulty: Medium | Language: java
// Runtime: 16 ms | Memory: 98.2 MB | Submitted: 2026-07-20

class Solution {
    List<Integer> path;
    List<List<Integer>> ans;

    void combi(int n,int k,int idx){
        if(path.size()==k){
            ans.add(new ArrayList<>(path));
            return;
        }
        for(int i = idx ; i <= n ; i++){
            path.add(i);
            combi(n,k,i+1);
            path.remove(path.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        ans = new ArrayList<>();
        path = new ArrayList<>();

        combi(n,k,1);
        return ans;
    }
}
