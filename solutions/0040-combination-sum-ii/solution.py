class Solution(object):
    def combinationSum2(self, candidates, target):
        result = []
        candidates.sort()
        def dfs(index,path,remaining):
            if remaining==0:
                result.append(list(path))
                return
            if remaining<0 or index==len(candidates):
                return
            path.append(candidates[index])
            dfs(index+1,path,remaining-candidates[index])
            path.pop()
            next_index = index+1
            while next_index<len(candidates) and candidates[next_index]==candidates[index]:
                next_index+=1
            dfs(next_index,path,remaining)
        dfs(0,[],target)
        return result
        
