# LeetCode 88. Merge Sorted Array
# URL: https://leetcode.com/problems/merge-sorted-array/
# Difficulty: Easy | Language: python
# Runtime: 0 ms | Memory: 12.5 MB | Submitted: 2025-06-08

class Solution(object):
    def merge(self, nums1, m, nums2, n):
        a=0
        if n==0:
            nums1.sort()
        else:
            for i in range(0,len(nums1)):
                if nums1[i]==0 :
                    nums1[i] = nums2[a]
                    a+=1
                    if a==n:
                        break
                else:
                    pass
            nums1.sort()
