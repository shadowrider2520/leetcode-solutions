#include <stdlib.h>
int subtractProductAndSum(int n) {
    int m = n;
    int pr = 1;
    int sum = 0;
    while (m) {
        int digit = m%10;
        sum+=digit;
        pr*=digit;
        m/=10;
    }
    return pr-sum;
}
