// LeetCode 872. Leaf-Similar Trees
// URL: https://leetcode.com/problems/leaf-similar-trees/
// Difficulty: Easy | Language: java
// Runtime: 6 ms | Memory: 43.8 MB | Submitted: 2026-01-30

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
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> li = new ArrayList<>();
        List<Integer> li1 = new ArrayList<>();
        dfs(root1,li);
        dfs(root2,li1);
        System.out.print(li+" "+li1);
        return li.equals(li1);
    }
    public void dfs(TreeNode root1,List<Integer> li){
        if(root1==null) return;
        if(root1.left==null && root1.right==null) li.add(root1.val);
        dfs(root1.left,li);
        dfs(root1.right,li);
    }
}
