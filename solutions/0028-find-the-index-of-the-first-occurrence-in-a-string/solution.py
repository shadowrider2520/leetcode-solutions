class Solution(object):
    def strStr(self, haystack, needle):
        l = []
        if needle not in haystack:
            return -1
        else:
            index = haystack.find(needle)
            l.append(index)
            return min(l)
