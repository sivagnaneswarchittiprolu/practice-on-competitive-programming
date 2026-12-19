// LeetCode 257. Binary Tree Paths
// URL: https://leetcode.com/problems/binary-tree-paths/
// Difficulty: Easy | Language: java
// Runtime: 1 ms | Memory: 43.8 MB | Submitted: 2026-07-16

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
    List<String> ans;
    StringBuilder sb;
    void helper(TreeNode root){
        if(root==null) return;
        int len = sb.length();
        sb.append(root.val);
        if(root.left!=null || root.right!=null){
            sb.append("->");
        }
        if(root.left==null && root.right==null){
            ans.add(sb.toString());
        }
        else{
            helper(root.left);
            helper(root.right);
        }
        sb.setLength(len);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        ans = new ArrayList<>();
        sb = new StringBuilder();
        helper(root);
        return ans;
    }
}
