class Solution(object):
    def partition(self, s):
        result = []
        def is_palindrome(sub):
            if sub==sub[::-1]:
                return True
        def dfs(index,path):
            if index==len(s):
                result.append(path[:])
                return
            for end in range(index+1,len(s)+1):
                sub = s[index:end]
                if is_palindrome(sub):
                    dfs(end,path+[sub])
        dfs(0,[])
        return result        
