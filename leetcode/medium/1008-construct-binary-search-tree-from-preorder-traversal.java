// LeetCode 1008. Construct Binary Search Tree from Preorder Traversal
// URL: https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/
// Difficulty: Medium | Language: java
// Runtime: 18 ms | Memory: 44.5 MB | Submitted: 2026-07-14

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
    public TreeNode bstFromPreorder(int[] pre) {
        
        TreeNode root = dfs(pre,0,pre.length-1);
        return root;
    }
    TreeNode dfs(int pre[],int pstart,int pend){
        System.out.println(pstart+" "+pend);
        if(pstart>pend) return null;
        TreeNode root = new TreeNode(pre[pstart]);
        int x = 0 ;
        for(int i = pstart+1 ; i <= pend ; i++){
            if(pre[i]<root.val) x++;
        }
        System.out.println(x);
        root.left = dfs(pre,pstart+1,pstart+x);
        root.right = dfs(pre,pstart+x+1,pend);
        return root;
    }
}
