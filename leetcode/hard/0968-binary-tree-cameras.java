// LeetCode 968. Binary Tree Cameras
// URL: https://leetcode.com/problems/binary-tree-cameras/
// Difficulty: Hard | Language: java
// Runtime: 0 ms | Memory: 44.4 MB | Submitted: 2026-07-11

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
    int count ;
    private int dfs(TreeNode root){
        if(root==null) return 2;
        // if(root)
        int left = dfs(root.left);
        int right = dfs(root.right);
        if(left==0 || right==0){
            count++;
            return 1;
        }
        if(left==1 || right==1){
            return 2;
        }
        // count++;
        return 0;
        
    }
    public int minCameraCover(TreeNode root) {
        count = 0;
        if(dfs(root)==0) count++;   
        return count;
    }
}
