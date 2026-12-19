// LeetCode 199. Binary Tree Right Side View
// URL: https://leetcode.com/problems/binary-tree-right-side-view/
// Difficulty: Medium | Language: java
// Runtime: 1 ms | Memory: 43.7 MB | Submitted: 2026-07-11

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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> li = new ArrayList<>();
        if(root==null) return li;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int qs = q.size();
            int val = 0 ;
            for(int i = 0 ; i < qs ; i++){
                TreeNode nn = q.remove();
                val = nn.val;
                if(nn.left!=null) q.add(nn.left);
                if(nn.right!=null) q.add(nn.right);
            }
            li.add(val);
        }
        return li;
    }
}
