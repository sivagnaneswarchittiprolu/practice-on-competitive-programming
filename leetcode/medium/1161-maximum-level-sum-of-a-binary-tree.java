// LeetCode 1161. Maximum Level Sum of a Binary Tree
// URL: https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/
// Difficulty: Medium | Language: java
// Runtime: 9 ms | Memory: 49 MB | Submitted: 2026-07-12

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
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        int max = Integer.MIN_VALUE;
        int level = 0;
        int mlevel = 0;
        q.offer(root);
        while(!q.isEmpty()){
            level++;
            int qs = q.size();
            int cs =0;
            for(int i = 0 ; i < qs ; i++){
                TreeNode node = q.remove();
                cs+=node.val;
                if(node.left!=null) q.offer(node.left);
                if(node.right!=null) q.offer(node.right);
            }
            if(max<cs){
                max = cs;
                mlevel = level;
            }
        }
        return mlevel;
    }
}
