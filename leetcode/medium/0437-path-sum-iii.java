// LeetCode 437. Path Sum III
// URL: https://leetcode.com/problems/path-sum-iii/
// Difficulty: Medium | Language: java
// Runtime: 6 ms | Memory: 45.8 MB | Submitted: 2026-07-13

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
    int count;
    int target;
    long sum;
    HashMap<Long,Integer> map = new HashMap<>();
    public int pathSum(TreeNode root, int targetSum) {
        target = targetSum;
        sum=0;
        map.put(0L,1);
        dfs(root);
        return count;
    }
    void dfs(TreeNode root){
        if(root==null) return ;
        sum+=root.val;
        if(map.containsKey(sum-target) ) count+=map.get(sum-target);
        map.put(sum,map.getOrDefault(sum,0)+1);
        dfs(root.left);
        dfs(root.right);
        map.put(sum,map.getOrDefault(sum,0)-1);
        if(map.get(sum)==0) map.remove(sum);
        sum-=root.val;
        // System.out.println(map);
    }
}
