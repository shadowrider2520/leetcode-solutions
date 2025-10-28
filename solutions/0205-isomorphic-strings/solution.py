class Solution(object):
    def isIsomorphic(self, s, t):
        if len(s)!=len(t):
                    return false
        map_s_t = {}
        map_t_s = {}
        for i in range(len(s)):
            c1 = s[i]
            c2 = t[i]
            if c1 in map_s_t:
                if map_s_t[c1]!=c2:
                    return False
            else:
                map_s_t[c1]=c2
            if c2 in map_t_s:
                if map_t_s[c2]!=c1:
                    return False
            else:
                map_t_s[c2]=c1

        return True

        
