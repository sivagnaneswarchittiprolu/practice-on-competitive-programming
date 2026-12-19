// LeetCode 145. Binary Tree Postorder Traversal
// URL: https://leetcode.com/problems/binary-tree-postorder-traversal/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 43.3 MB | Submitted: 2026-07-08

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
    void dfs(TreeNode root,List<Integer> li){
        if(root==null) return;
        dfs(root.left,li);
        dfs(root.right,li);
        li.add(root.val);
    }
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        dfs(root,ans);
        return ans;
    }
}
