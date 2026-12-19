// LeetCode 1379. Find a Corresponding Node of a Binary Tree in a Clone of That Tree
// URL: https://leetcode.com/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/
// Difficulty: Easy | Language: java
// Runtime: 2 ms | Memory: 53.1 MB | Submitted: 2026-07-10

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    TreeNode ret;
    public void dfs(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        if(original==null || cloned==null) return ;
        if(target==original) ret = cloned;
        dfs(original.left,cloned.left,target);
        dfs(original.right,cloned.right,target);
        
    }
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        ret = null;
        dfs(original,cloned,target);
        return ret;
    }
}
