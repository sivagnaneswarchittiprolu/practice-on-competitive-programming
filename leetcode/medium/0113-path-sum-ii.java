// LeetCode 113. Path Sum II
// URL: https://leetcode.com/problems/path-sum-ii/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 45.3 MB | Submitted: 2026-07-16

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<List<Integer>> ans;
    List<Integer> path;
    int target;
    void helper(TreeNode root,int sum){
        if(root==null) return;
        path.add(root.val);
        sum+=root.val;
        if(root.left==null && root.right==null){
            if(sum==target){
                ans.add(new ArrayList<>(path));
            }
        }
        else{
            helper(root.left,sum);
            helper(root.right,sum);
        }
        sum-=root.val;
        path.remove(path.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        ans = new ArrayList<>();
        path = new ArrayList<>();
        target = targetSum;
        helper(root,0);
        return ans;
    }
}
