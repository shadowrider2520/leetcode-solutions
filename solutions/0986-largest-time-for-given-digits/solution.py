class Solution(object):
    def largestTimeFromDigits(self, arr):
        maxtime = [-1]                     # initialized with null then further added max time can be get
        def backtrack(path,used):      
            if len(path)==4:
                h = path[0]*10 + path[1]   # from 4 digit numbers extract hour
                m = path[2]*10 + path[3]   # from 4 digit number extract min
                if h<24 and m<60:          # if time is invalid:
                    total = h*60+m         # total min
                    if total>maxtime[0]:   # finding max min
                        maxtime[0]=total    
                return 
            for i in range(4):             # iterating throughout the given array
                if not used[i]:            # if the element not visited
                    used[i]=True           # mark element as visited
                    path.append(arr[i])    # adding them to path
                    backtrack(path,used)   # recursing
                    path.pop()             # cleaning the path for the next set
                    used[i]=False          # backtracking step
        backtrack([],[False]*4)            # initializing all the elements as not visited
        if maxtime[0]==-1:
            return ""                        
        h,m = divmod(maxtime[0],60)    # divide the maximum minutes into hours and min
        return "{:02d}:{:02d}".format(h, m)     

