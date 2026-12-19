// LeetCode 783. Minimum Distance Between BST Nodes
// URL: https://leetcode.com/problems/minimum-distance-between-bst-nodes/
// Difficulty: Easy | Language: java
// Runtime: 0 ms | Memory: 43 MB | Submitted: 2026-07-12

class Solution {
    Integer res = Integer.MAX_VALUE, pre = null;
    public int minDiffInBST(TreeNode root) {
        if (root.left != null) minDiffInBST(root.left);
        if (pre != null) res = Math.min(res, root.val - pre);
        pre = root.val;
        if (root.right != null) minDiffInBST(root.right);
        return res;
    }
}
