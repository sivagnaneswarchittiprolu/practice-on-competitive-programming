# LeetCode 136. Single Number
# URL: https://leetcode.com/problems/single-number/
# Difficulty: Easy | Language: python
# Runtime: 0 ms | Memory: 13.8 MB | Submitted: 2026-01-02

class Solution(object):
    def singleNumber(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        xor = 0
        for i in nums:
            xor^=i
        return xor
