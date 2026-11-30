class Solution {
    fun maxArea(heights: IntArray): Int {
        var left = 0
        var right = heights.size -1
        var maxWater = 0

        while(left < right){
            val hLeft = heights[left]
            val hRight = heights[right]

            val currentWidth = right - left
            val currentHeight = Math.min(hLeft, hRight)
            val currentWater = currentWidth * currentHeight

            maxWater = Math.max(currentWater, maxWater)

            if (hLeft< hRight){
                left++
            }else{
                right--
            }
        }
        return maxWater
}
}
