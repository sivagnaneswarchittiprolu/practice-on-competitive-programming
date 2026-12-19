// LeetCode 1022. Sum of Root To Leaf Binary Numbers
// URL: https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 44 MB | Submitted: 2026-02-24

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
    int sum ;
    Solution(){
        sum = 0;
    }
    void dfs(TreeNode root, int curr){
        if(root==null) return;
        curr = (curr<<1) | root.val;
        if(root.left==null && root.right==null){
            sum+=curr;
        }
        dfs(root.left,curr);
        dfs(root.right,curr);
    }
    public int sumRootToLeaf(TreeNode root) {
        if(root==null) return 0;
        dfs(root,0);
        return sum ;
    }
}
