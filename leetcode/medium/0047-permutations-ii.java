// LeetCode 47. Permutations II
// URL: https://leetcode.com/problems/permutations-ii/
// Difficulty: Medium | Language: java
// Runtime: 36 ms | Memory: 47.4 MB | Submitted: 2026-07-18

class Solution {
    Set<List<Integer>> ans;
    List<Integer> path;
    void dfs(int[] nums,boolean arr[]){
        if(path.size()==arr.length){
            ans.add(new ArrayList<>(path));
        }
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i]) continue;
            path.add(nums[i]);
            arr[i] = true;
            dfs(nums,arr);
            arr[i]=false;
            path.remove(path.size()-1);
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        ans = new HashSet<>();
        path = new ArrayList<>();
        boolean arr[] = new boolean[nums.length];
            dfs(nums,arr);
            return new ArrayList<>(ans);
    }
}
