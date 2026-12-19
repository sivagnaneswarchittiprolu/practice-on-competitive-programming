// LeetCode 129. Sum Root to Leaf Numbers
// URL: https://leetcode.com/problems/sum-root-to-leaf-numbers/
// Difficulty: Medium | Language: java
// Runtime: 0 ms | Memory: 42.8 MB | Submitted: 2026-07-12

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
    int sum;
    public int sumNumbers(TreeNode root) {
        sum = 0;
        dfs(root,0);
        return sum;
    }
    void dfs(TreeNode root,int cal){
        if(root==null) return;
        cal = cal*10+root.val;
        if(root.left==null && root.right==null){
            sum+=cal;
        }
        dfs(root.left,cal);
        dfs(root.right,cal);
    }
}
