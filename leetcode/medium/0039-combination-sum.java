// LeetCode 39. Combination Sum
// URL: https://leetcode.com/problems/combination-sum/
// Difficulty: Medium | Language: java
// Runtime: 4 ms | Memory: 46.4 MB | Submitted: 2026-07-20

class Solution {
    Set<List<Integer>> ans;
    List<Integer> li;
    int targetsum;
    void dfs(int[] arr,int sum,int i){
        if(sum>targetsum || i>=arr.length) return;
        if(sum==targetsum){
            ans.add(new ArrayList<>(li));
        }
        li.add(arr[i]);
        dfs(arr,sum+arr[i],i);
        li.remove(li.size()-1);
        dfs(arr,sum,i+1);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        targetsum = target;
        ans = new HashSet<>();
        li = new ArrayList<>();
        dfs(candidates,0,0);
        return new ArrayList<>(ans);
    }
}
