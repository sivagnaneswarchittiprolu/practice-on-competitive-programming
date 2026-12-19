// LeetCode 965. Univalued Binary Tree
// URL: https://leetcode.com/problems/univalued-binary-tree/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 43 MB | Submitted: 2026-07-11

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
    TreeNode same = null;
    public boolean isUnivalTree(TreeNode root) {
        if(root==null) return true;
        if(same==null) same = root;
        else if(same.val != root.val) return false;
        return isUnivalTree(root.left) && isUnivalTree(root.right);
    }
}
