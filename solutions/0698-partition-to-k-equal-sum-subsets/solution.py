class Solution(object):
    def canPartitionKSubsets(self, nums, k):
        total = sum(nums)
        if total % k != 0:
            return False
        target = total // k
        buckets = [0] * k
        nums.sort(reverse=True)

        def backtrack(i):
            if i == len(nums):
                return all(b == target for b in buckets)
            for j in range(k):
                if buckets[j] + nums[i] <= target:
                    buckets[j] += nums[i]
                    if backtrack(i + 1):
                        return True
                    buckets[j] -= nums[i]
                    if buckets[j] == 0:
                        break
            return False

        return backtrack(0)
