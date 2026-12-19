// LeetCode 105. Construct Binary Tree from Preorder and Inorder Traversal
// URL: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
// Difficulty: Medium | Language: java
// Runtime: 2 ms | Memory: 46.5 MB | Submitted: 2026-07-13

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
    public TreeNode buildTree(int[] p, int[] i) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int j = 0 ; j < i.length ; j++){
            map.put(i[j],j);
        }
        TreeNode root = build(p,0,p.length-1,i,0,i.length-1,map);
        return root;
    }
    TreeNode build(int p[],int pstart,int pend,int[] i,int istart,int iend,Map<Integer,Integer> map){
        if(pstart>pend || istart>iend) return null;
        TreeNode node = new TreeNode(p[pstart]);
        int idx = map.get(node.val);
        int x = idx - istart;
        node.left = build(p,pstart+1,pstart+x,i,istart,idx-1,map);
        node.right = build(p,pstart+x+1,pend,i,idx+1,iend,map);
        return node;

    }
}
