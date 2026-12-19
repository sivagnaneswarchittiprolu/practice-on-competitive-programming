# LeetCode 1979. Find Greatest Common Divisor of Array
# URL: https://leetcode.com/problems/find-greatest-common-divisor-of-array/
# Difficulty: Easy | Language: python
# Runtime: 0 ms | Memory: 12.6 MB | Submitted: 2026-07-18

class Solution(object):
    def findGCD(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def gcd(self,a,b) :
            if b==0 :
                return a
            return gcd(self,b,a%b)
        return gcd(self,min(nums),max(nums))
