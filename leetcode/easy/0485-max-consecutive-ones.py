# LeetCode 485. Max Consecutive Ones
# URL: https://leetcode.com/problems/max-consecutive-ones/
# Difficulty: Easy | Language: python
# Runtime: 16 ms | Memory: 13.7 MB | Submitted: 2025-06-26

class Solution(object):
    def findMaxConsecutiveOnes(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        curstreak = 0
        maxstreak = 0
        for i in nums:
            if i == 0:
                curstreak = 0
            if i == 1 :
                curstreak += 1
            if curstreak > maxstreak :
                maxstreak = curstreak
        return maxstreak
