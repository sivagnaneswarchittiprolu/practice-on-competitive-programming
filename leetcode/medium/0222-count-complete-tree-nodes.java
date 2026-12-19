// LeetCode 222. Count Complete Tree Nodes
// URL: https://leetcode.com/problems/count-complete-tree-nodes/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 49.2 MB | Submitted: 2026-07-22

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
    public int countNodes(TreeNode root) {
        if(root==null) return 0;
        int left = countNodes(root.left);
        int right = countNodes(root.right);
        return 1+left+right;
    }
}
