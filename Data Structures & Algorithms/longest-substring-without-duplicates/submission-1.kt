class Solution {
    fun lengthOfLongestSubstring(s: String): Int {
        val lastSeen = mutableMapOf<Char,Int>()
        var left = 0
        var maxLength = 0

        for (right in 0 until s.length){
            val char = s[right]

            if (lastSeen.containsKey(char))
                left = maxOf(left, lastSeen[char]!! +1)

            lastSeen[char] = right
            maxLength = maxOf(maxLength, right - left+1)

        }
    return maxLength
    }
}
