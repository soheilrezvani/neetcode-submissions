class Solution {
    fun characterReplacement(s: String, k: Int): Int {
       
       val count = IntArray(26)
       var result = 0
       var maxF = 0
       var i = 0
        for (j in s.indices){
            count[s[j] - 'A']++
            maxF = maxOf(maxF,count[s[j] - 'A'])

            if ((j-i + 1) - maxF > k) {
                count[s[i] - 'A']--
                i++
            }
            result = maxOf(result,j-i+1)    
       }
        return result 
    }
}
