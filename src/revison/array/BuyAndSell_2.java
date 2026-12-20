public int maxProfit(int[] prices)
{
    int buyPrice = prices[0], profit = 0;
    for (int i = 1; i < prices.length; i++)
    {
        if (buyPrice > prices[i])
        {
            buyPrice = prices[i];
        }
        else
        {
            profit += prices[i] - buyPrice;
            buyPrice = prices[i];
        }
    }
    return profit;
}
