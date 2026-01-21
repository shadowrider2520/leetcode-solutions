class Solution(object):
    def combinationSum(self, candidates, target):
        result = []
        def dfs(index,path,remaining):
            if remaining==0:
                result.append(list(path))
                return
            elif remaining<0 or index==len(candidates):
                return
            path.append(candidates[index])
            dfs(index,path,remaining-candidates[index])
            path.pop()
            dfs(index+1,path,remaining)
        dfs(0,[],target)
        return result 

        
