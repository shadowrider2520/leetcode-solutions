class Solution(object):
    def lengthOfLastWord(self, s):
        sl = s.split()
        count = 0
        for char in sl[len(sl)-1]:
            count+=1
        return count
