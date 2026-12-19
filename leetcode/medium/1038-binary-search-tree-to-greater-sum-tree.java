// LeetCode 1038. Binary Search Tree to Greater Sum Tree
// URL: https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 42.7 MB | Submitted: 2026-07-12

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
    public TreeNode bstToGst(TreeNode root) {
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
