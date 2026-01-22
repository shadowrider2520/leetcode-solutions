class Solution(object):
    def isAdditiveNumber(self, num):
        n = len(num)
        def valid(num_str):
            return not (len(num_str)>1 and num_str[0]=="0")
        def dfs(i,j,k):
            a,b = int(num[:i]),int(num[i:j])
            while k<n:
                c=a+b
                c_str = str(c)
                if not num.startswith(c_str,k):
                    return False
                k+=len(c_str)
                a,b=b,c
            return True
        for i in range(1,n):
            for j in range(i+1,n):
                first,second = num[:i],num[i:j]
                if not valid(first) or not valid(second):
                    continue
                if dfs(i,j,j):
                    return True
        return False
