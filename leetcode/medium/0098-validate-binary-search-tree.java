// LeetCode 98. Validate Binary Search Tree
// URL: https://leetcode.com/problems/validate-binary-search-tree/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 45.4 MB | Submitted: 2026-07-12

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
    List<Integer> li ;
    Solution(){
        li = new ArrayList<>();
    }
    void dfs(TreeNode root){
        if(root==null) return;
        dfs(root.left);
        li.add(root.val);
        dfs(root.right);
    }
    public boolean isValidBST(TreeNode root) {
        dfs(root);
        int og = li.get(0);
        for(int i = 1 ; i < li.size() ; i++){
            int og2 = li.get(i);
            if(og>=og2) return false;
            og = og2;
        }
        return true;
    }
}
