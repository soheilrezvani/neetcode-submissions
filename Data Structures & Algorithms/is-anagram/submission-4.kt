class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        
        if (s.length == t.length){
        var tempT = t

        for (i in 0 until s.length){
            if (tempT.contains(s[i])){
                tempT = tempT.replaceFirst(s[i].toString(),"")
            }else
            return false
        }
        return true
    }else 
    return false
    }
}
