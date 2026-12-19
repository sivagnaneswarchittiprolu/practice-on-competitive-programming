// LeetCode 701. Insert into a Binary Search Tree
// URL: https://leetcode.com/problems/insert-into-a-binary-search-tree/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 47.1 MB | Submitted: 2026-04-01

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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode node = new TreeNode(val);
        TreeNode og = root;
        if(root==null) return node;
        while(root!=null){
            if(root.left==null && root.val>val){
                root.left = node;
                return og;
            }
            else if(root.right == null && root.val<val){
                root.right = node;
                return og;
            }
            else if(root.val>val) root = root.left;
            else root = root.right;
        }
        return null;
    }
}
