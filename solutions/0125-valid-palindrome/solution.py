class Solution(object):
    def isPalindrome(self, s):
        s = s.lower()
        for i in s:
            if not i.isalnum() or i==" ":
                s=s.replace(i,"")
        reverse = s[::-1]
        if reverse==s:
            return True
        else:
            return False


        
