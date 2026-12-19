// LeetCode 78. Subsets
// URL: https://leetcode.com/problems/subsets/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 43.6 MB | Submitted: 2026-12-08

class Solution {
    List<List<Integer>> ans;
    int n;
    public List<List<Integer>> subsets(int[] nums) {
        ans = new ArrayList<>();
        n = nums.length;
        dfs(new ArrayList<>(),0,nums);
        return ans;
    }
    public void dfs(List<Integer> li,int idx,int nums[]){
        if(idx==n){
            ans.add(new ArrayList<>(li));
            return;
        }
        dfs(li,idx+1,nums);
        li.add(nums[idx]);
        dfs(li,idx+1,nums);
        li.remove(li.size()-1);

    }
}
