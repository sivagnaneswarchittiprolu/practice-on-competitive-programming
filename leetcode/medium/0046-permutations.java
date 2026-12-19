// LeetCode 46. Permutations
// URL: https://leetcode.com/problems/permutations/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 45.6 MB | Submitted: 2026-07-20

class Solution {
    List<List<Integer>> ans;
    List<Integer> path;
    boolean vis[];
    void perm(int idx,int[] nums){
        if(idx==vis.length){
            ans.add(new ArrayList<>(path));
        }
        for(int i = 0 ; i < nums.length ; i++){
            if(vis[i]) continue;
            vis[i] = true;
            path.add(nums[i]);
            perm(idx+1,nums);
            path.remove(path.size()-1);
            vis[i] = false;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        ans = new ArrayList<>();
        path = new ArrayList<>();
        vis = new boolean[nums.length];
        perm(0,nums);
        return ans;
    }
}
