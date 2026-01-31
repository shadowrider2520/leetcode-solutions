class Solution(object):
    def ambiguousCoordinates(self, s):
        digits = s[1:-1]
        result = []

        def validnumbers(part):
            res = []
            if part=="0" or part[0]!="0":
                res.append(part)
            for i in range(1,len(part)):
                left,right=part[:i],part[i:]
                if (left=="0" or left[0]!="0") and right[-1]!="0":
                    res.append(left + "." + right)
            return res

        for i in range(1,len(digits)):
            left,right=digits[:i],digits[i:]
            for l in validnumbers(left):
                for r in validnumbers(right):
                    result.append("(" + l + ", " + r + ")")
        return sorted(result)
