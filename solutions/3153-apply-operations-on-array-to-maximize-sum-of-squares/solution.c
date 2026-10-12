#include <stdio.h>
#include <stdlib.h>

#define MOD 1000000007

int maxSum(int* nums, int numsSize, int k) {
    int cnt[31] = {0};
    
    for (int i = 0; i < numsSize; i++) {
        for (int b = 0; b < 31; b++) {
            if (nums[i] & (1 << b)) {
                cnt[b]++;
            }
        }
    }
    
    long long ans = 0;
    for (int t = 0; t < k; t++) {
        long long x = 0;
        for (int b = 0; b < 31; b++) {
            if (cnt[b] > 0) {
                x |= (1LL << b);
                cnt[b]--;
            }
        }
        ans = (ans + x * x) % MOD;
    }
    
    return (int)ans;
}
