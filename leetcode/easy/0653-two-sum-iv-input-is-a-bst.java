// LeetCode 653. Two Sum IV - Input is a BST
// URL: https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
// Difficulty: Easy | Language: java
// Runtime: 5 ms | Memory: 46.9 MB | Submitted: 2026-03-04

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
    void dfs(TreeNode root, Set<Integer> set){
        if(root==null) return;
        set.add(root.val);
        dfs(root.left,set);
        dfs(root.right,set);
    }
    public boolean findTarget(TreeNode root, int k) {
        Set<Integer> set = new HashSet<>();
        dfs(root,set);
        for(int i : set){
            if(set.contains(k-i) && i!=(k-i)) return true;
        }
        return false;
    }
}
