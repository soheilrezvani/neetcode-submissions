class Solution {
    fun isValid(str: String): Boolean {
     var s = str

    while((s.contains("()"))||s.contains("{}")||s.contains("[]")){
       s = s.replace("()", "")
       s = s.replace("{}","")
       s = s.replace("[]","")
    }
    return s.isEmpty()
    }
}
