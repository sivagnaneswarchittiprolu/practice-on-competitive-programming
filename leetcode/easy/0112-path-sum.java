// LeetCode 112. Path Sum
// URL: https://leetcode.com/problems/path-sum/
// Difficulty: Easy | Language: java
// Runtime: 21 ms | Memory: 46.1 MB | Submitted: 2026-12-19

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
    boolean ans;
    int target;
    void dfs(TreeNode root,int sum){
        if(root==null || ans) return;
        if(root.left==null && root.right==null){
            if(sum==target)ans = true;
            return;
        }
        System.out.println(sum);
        if(root.left!=null)dfs(root.left,sum+root.left.val);
        if(root.right!=null)dfs(root.right,sum+root.right.val);
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        ans = false;
        if(root==null) return false;
        target = targetSum;
        dfs(root,root.val);
        return ans;
    }
}
