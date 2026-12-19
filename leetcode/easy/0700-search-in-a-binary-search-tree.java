// LeetCode 700. Search in a Binary Search Tree
// URL: https://leetcode.com/problems/search-in-a-binary-search-tree/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 47.3 MB | Submitted: 2026-01-30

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
    public TreeNode searchBST(TreeNode root, int val) {
        if(root==null) return root;
        while(root!=null){
            if(root.val==val) return root;
            else if(root.val>val){
                if(root.left!=null) root = root.left;
                else return null;
            }
            else{
                if(root.right!=null) root = root.right;
                else return null;
            }
        }
        return null;
    }
}
