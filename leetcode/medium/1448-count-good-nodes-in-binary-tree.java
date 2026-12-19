// LeetCode 1448. Count Good Nodes in Binary Tree
// URL: https://leetcode.com/problems/count-good-nodes-in-binary-tree/
// Difficulty: Medium | Language: java
// Runtime: 2 ms | Memory: 57.3 MB | Submitted: 2026-01-30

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
    public int goodNodes(TreeNode root) {
        return dfs(root,root.val);
    }
    public int dfs(TreeNode root,int max){
        if(root==null) return 0;
        int count = 0;
        if(root.val>=max){
            count++;
        }
        max = Math.max(root.val,max);
        count+=dfs(root.left,max);
        count+=dfs(root.right,max);
        return count;
    }
}
