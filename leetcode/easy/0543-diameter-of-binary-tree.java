// LeetCode 543. Diameter of Binary Tree
// URL: https://leetcode.com/problems/diameter-of-binary-tree/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 47.3 MB | Submitted: 2026-07-12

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
    int max;
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null) return 0;
        max = 0 ;
        dfs(root);
        return max;
    }
    int dfs(TreeNode root){
        if(root==null) return 0;
        int left = dfs(root.left); 
        int right = dfs(root.right);
        max = Math.max(max,left+right);
        return 1+Math.max(left,right);
    }
}
