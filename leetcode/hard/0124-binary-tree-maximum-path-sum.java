// LeetCode 124. Binary Tree Maximum Path Sum
// URL: https://leetcode.com/problems/binary-tree-maximum-path-sum/
// Difficulty: Hard | Language: java
// Runtime: 1 ms | Memory: 46.8 MB | Submitted: 2026-07-15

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
    int sum;
    public int maxPathSum(TreeNode root) {
        sum = Integer.MIN_VALUE;
        dfs(root);
        return sum;
    }
    int dfs(TreeNode root){
        if(root==null) return 0;
        int left = Math.max(0,dfs(root.left));
        int right = Math.max(0,dfs(root.right));
        sum = Math.max(left+right+root.val,sum);
        return root.val+Math.max(right,left);
    }
}
