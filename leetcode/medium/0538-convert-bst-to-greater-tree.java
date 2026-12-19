// LeetCode 538. Convert BST to Greater Tree
// URL: https://leetcode.com/problems/convert-bst-to-greater-tree/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 47.6 MB | Submitted: 2026-07-11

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
    int count;
    public TreeNode convertBST(TreeNode root) {
        count = 0 ;
        dfs(root);
        return root;
    }
    void dfs(TreeNode root){
        if(root==null) return;
        dfs(root.right);
        // System.out.println(root.val);
        count+=root.val;
        root.val = count;
        dfs(root.left);
    }
}
