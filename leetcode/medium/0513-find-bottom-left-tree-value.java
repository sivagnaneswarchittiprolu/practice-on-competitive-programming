// LeetCode 513. Find Bottom Left Tree Value
// URL: https://leetcode.com/problems/find-bottom-left-tree-value/
// Difficulty: Medium | Language: java
// Runtime: 50 ms | Memory: 50.4 MB | Submitted: 2026-07-08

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
    void dfs(TreeNode root,int curr){
        if(root==null) return ;
        System.out.println(curr+" "+max+" "+ans);
        if(curr>max){
            max = curr;
            ans = root.val;
        }
        dfs(root.left,curr+1);
        dfs(root.right,curr+1);
    }
    int ans;
    int max;
    public int findBottomLeftValue(TreeNode root) {
        ans = 0;
        max = 0 ;
        dfs(root,1);
        return ans;
    }
}
