class Solution {
    fun maxProfit(prices: IntArray): Int {
       var maxProfit = 0
       var minBuy = prices[0]
       for (price in prices){
            minBuy = minOf(price,minBuy)               
            val currentProfit = price - minBuy
            if (currentProfit > maxProfit)
                maxProfit = currentProfit
             
       }
       return maxProfit 
    }
}
