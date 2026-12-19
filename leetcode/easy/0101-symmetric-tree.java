// LeetCode 101. Symmetric Tree
// URL: https://leetcode.com/problems/symmetric-tree/
// Difficulty: Easy | Language: java
// Runtime: 9 ms | Memory: 44.5 MB | Submitted: 2026-07-11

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
    public boolean isSymmetric(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        if(root==null) return true;
        q.add(root);
        while(!q.isEmpty()){
            int qs = q.size();
            List<Integer> og = new ArrayList<>();
            for(int i = 0 ; i < qs ; i++){
                TreeNode nn = q.remove();
                if(nn.left!=null){
                    q.add(nn.left);
                    og.add(nn.left.val);
                }else og.add(-101);
                if(nn.right!=null){
                    q.add(nn.right);
                    og.add(nn.right.val);
                }else og.add(-101);
            }
            System.out.println(og);
            int i = 0; 
            int j = og.size()-1;
            while(i<=j){
                if(og.get(i)!=og.get(j)){
                    return false;
                }
                i++;j--;
            }
        }
        return true;
    }
}
