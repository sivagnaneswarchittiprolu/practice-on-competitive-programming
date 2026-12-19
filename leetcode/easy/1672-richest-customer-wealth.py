# LeetCode 1672. Richest Customer Wealth
# URL: https://leetcode.com/problems/richest-customer-wealth/
# Difficulty: Easy | Language: python
# Runtime: 0 ms | Memory: 12.4 MB | Submitted: 2025-08-21

class Solution(object):
    def maximumWealth(self, accounts):
        """
        :type accounts: List[List[int]]
        :rtype: int
        """
        rich = 0
        for i in accounts:
            count = 0
            for j in i:
                count+=j
            if rich < count :
                rich = count
        return rich
