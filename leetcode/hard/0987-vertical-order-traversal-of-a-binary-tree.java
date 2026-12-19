// LeetCode 987. Vertical Order Traversal of a Binary Tree
// URL: https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
// Difficulty: Hard | Language: java
// Runtime: 3 ms | Memory: 43.8 MB | Submitted: 2026-07-17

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
    class Pair{
        int x,y,data;
        Pair(int x,int y,int val){
            this.x = x;
            this.y = y;
            data = val;
        }
    }
    PriorityQueue<Pair> q;
    List<List<Integer>> ans;
    int min;
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        ans = new ArrayList<>();
        int min = Integer.MIN_VALUE ;
        q = new PriorityQueue<>((a,b)->{
            if(a.y!=b.y) return a.y-b.y;
            if(a.x!=b.x) return a.x-b.x;
            return a.data-b.data;
        });
        dfs(root,0,0);
        List<Integer> li = new ArrayList<>();
        while(q.size()>0){
            Pair p = q.remove();
            int row = p.x;
            int col = p.y;
            int val = p.data;
            if(min!=Integer.MIN_VALUE && col!=min){
                // min++;
                ans.add(new ArrayList<>(li));
                li = new ArrayList<>();
            }
            li.add(val);
            min = col;
        }
        ans.add(new ArrayList<>(li));
        return ans;
    }
    void dfs(TreeNode root,int row,int col){
        if(root==null) return;
        min = Math.min(min,col);
        q.add(new Pair(row,col,root.val));
        dfs(root.left,row+1,col-1);
        dfs(root.right,row+1,col+1);
    }
}
