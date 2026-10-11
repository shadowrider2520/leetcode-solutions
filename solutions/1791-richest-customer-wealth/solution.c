int maximumWealth(int** accounts, int accountsSize, int* accountsColSize) {
    int mw=0;
    
    for (int i = 0;i<accountsSize;i++) {
        long long s  =  0;
        for (int j = 0;j<*accountsColSize;j++) {
            s+=accounts[i][j];
        }
        if (s>mw) {
            mw = s;
        }
    }
    return mw;
}
