class Solution {
    fun topKFrequent(nums: IntArray, k: Int): IntArray {
        nums.sort()
        val sizeList = mutableListOf<Pair<Int, Int>>()
         var inc = 1
        for (i in 0 until nums.size){ 
            val temp = nums[i]
            if ((i < nums.size - 1) && (temp == nums[i+1])){
                inc++
            }else{
                sizeList.add(Pair(nums[i],inc))
                inc = 1
            }
        }
       
        sizeList.sortByDescending { it.second }
        val resultArray = IntArray(k)
        for (i in 0 until k){
            resultArray[i] = sizeList[i].first
        }
        return resultArray
    }
}
