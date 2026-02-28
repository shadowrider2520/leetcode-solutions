class Solution(object):
    def maxProfit(self, prices):
        min_price = float('inf')
        max_profit = 0
        for price in prices:
            min_price = min(price,min_price)
            profit = price-min_price
            max_profit  = max(profit,max_profit)
        return max_profit
