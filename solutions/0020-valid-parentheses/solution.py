class Solution:
    def isValid(self, s):
        pairs = ["()", "{}", "[]"]
        
        # Keep removing valid pairs until no more can be removed
        while any(p in s for p in pairs):
            for p in pairs:
                s = s.replace(p, "")
        
        # If string is empty, all brackets were matched
        return len(s) == 0
