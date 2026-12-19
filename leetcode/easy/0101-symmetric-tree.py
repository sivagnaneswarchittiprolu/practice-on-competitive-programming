# LeetCode 101. Symmetric Tree
# URL: https://leetcode.com/problems/symmetric-tree/
# Difficulty: Easy | Language: python3
# Runtime: 0 ms | Memory: 19.4 MB | Submitted: 2026-07-11

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isSymmetric(self, root: Optional[TreeNode]) -> bool:
        def dfs(r1,r2):
            if r1==None and r2==None:
                return True
            if r1==None or r2==None:
                return False
            if r1.val!=r2.val:
                return False
            return dfs(r1.left,r2.right) and dfs(r1.right,r2.left)
        return dfs(root,root)
