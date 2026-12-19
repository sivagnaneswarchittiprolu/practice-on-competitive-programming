// LeetCode 111. Minimum Depth of Binary Tree
// URL: https://leetcode.com/problems/minimum-depth-of-binary-tree/
// Difficulty: Easy | Language: java
// Runtime: 5 ms | Memory: 82.2 MB | Submitted: 2026-07-10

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
    public int minDepth(TreeNode root) {
        if(root==null) return 0;
        int left = minDepth(root.left);
        int right = minDepth(root.right);
        if(right==0 && left==0) return 1;
        if(right==0 && left!=0) return 1+left;
        if(right!=0 && left==0) return 1+right;
        return 1+Math.min(left,right);
    }
}
