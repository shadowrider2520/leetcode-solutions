class Solution(object):
    def merge(self, nums1, m, nums2, n):
        merged = nums1[:m]+nums2
        merged.sort()
        for i in range(m+n):
            nums1[i]=merged[i]


        
