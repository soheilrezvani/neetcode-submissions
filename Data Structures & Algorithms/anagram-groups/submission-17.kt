class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val result = mutableListOf<MutableList<String>>()
        val visited = BooleanArray(strs.size)
        for (i in 0 until strs.size){
            //"act" comapre to "pots","tops"
            if (visited[i]) continue
            
            val temp = mutableListOf<String>()
            temp.add(strs[i])
            visited[i] = true

            for (j in i+1 until strs.size){
                if (!visited[j] && isAnagram(strs[i],strs[j])){
                    temp.add(strs[j])
                    visited[j] = true
                }
            }
            result.add(temp)
            
        } 
        return result
    }


    fun isAnagram(s: String, t: String): Boolean {
        if (s.length != t.length) return false

        var tempT = t
        for (i in 0 until s.length) {
            val charStr = s[i].toString()
            if (tempT.contains(charStr)) {
                tempT = tempT.replaceFirst(charStr, "")
            } else {
                return false
            }
        }
        return true
    }
}
