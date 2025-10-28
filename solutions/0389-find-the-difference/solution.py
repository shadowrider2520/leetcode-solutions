class Solution(object):
    def findTheDifference(self, s, t):
        s = list(s)
        t = list(t)
        for char in s:
            if char in t:
                t.remove(char)
        return t[0]
        
