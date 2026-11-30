class Solution {
    fun search(nums: IntArray, target: Int): Int {

        var left = 0 
        var right = nums.size - 1
        while (left <= right){
            var mid = left + (right - left) / 2

            if (nums[mid] == target)
            return mid

            //check whether the left side is sorted
            if (nums[left] <=  nums[mid]){
                if (target >= nums[left] && target < nums[mid]){
                    right = mid - 1 //target is in the left sorted portion    
                }else{
                    left = mid + 1 //target is in the right portion
                }
            } else {
                if (target > nums[mid] && target <= nums[right]){
                    left = mid + 1
                }else {
                    right = mid - 1
                }
            }
        }
        return -1
    }
}
