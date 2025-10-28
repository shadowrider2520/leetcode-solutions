class Solution(object):
    def wordPattern(self, pattern, s):
        ls = s.split()
        lp = list(pattern)
        if len(ls)!=len(lp):
            return False
        mapping = {}
        used_words = set()
        for i in range(len(lp)):
            char = lp[i]
            word = ls[i]
            if char in mapping:
                if mapping[char]!=word:
                    return False
            else:
                if word in used_words:
                    return False
                mapping[char]=word
                used_words.add(word)
        return True

