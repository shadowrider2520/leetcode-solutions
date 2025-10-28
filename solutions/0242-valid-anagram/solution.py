class Solution(object):
    def isAnagram(self, s, t):
        if sorted(list(s.lower()))==sorted(list(t.lower())):
            return True
        else:
            return False
        
