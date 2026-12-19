# LeetCode 268. Missing Number
# URL: https://leetcode.com/problems/missing-number/
# Difficulty: Easy | Language: python
# Runtime: 19 ms | Memory: 13.4 MB | Submitted: 2025-06-28

class Solution(object):
    def missingNumber(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        n = len(nums)
        nums.sort()
        if n!=nums[n-1]:
            return n
        for i in range(0,n):
            if i!=nums[i] :
                return i
