// LeetCode 110. Balanced Binary Tree
// URL: https://leetcode.com/problems/balanced-binary-tree/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 45.8 MB | Submitted: 2026-07-12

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
    boolean max;
    public boolean isBalanced(TreeNode root) {
        if(root==null) return true;
        max = true ;
        dfs(root);
        return max;
    }
    int dfs(TreeNode root){
        if(root==null) return 0;
        int left = dfs(root.left); 
        int right = dfs(root.right);
        if(Math.abs(left-right)>=2) max = false;
        return 1+Math.max(left,right);
    }
}
