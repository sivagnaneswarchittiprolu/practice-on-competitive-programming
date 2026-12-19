// LeetCode 1339. Maximum Product of Splitted Binary Tree
// URL: https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/
// Difficulty: Medium | Language: java
// Runtime: 6 ms | Memory: 60.8 MB | Submitted: 2026-01-07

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
    long sum = 0 ;
    long max = 0 ;
    public int maxProduct(TreeNode root) {
        sum = sum(root);
        sum(root);
        long m = 1000000007;
        return (int)(max%m);
    }
    public long sum(TreeNode root){
        if(root==null) return 0;
        long subsum = root.val + sum(root.left) + sum(root.right);
        if(sum>0){
            max = Math.max(max,subsum*(sum-subsum));
        }
        return subsum;
    }
}
