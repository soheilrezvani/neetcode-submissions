class Solution {
    fun isPalindrome(s: String): Boolean {
        var reversedStr = ""
        val cleanStr = s.filter { it.isLetterOrDigit() }.lowercase()
        var i = cleanStr.length - 1

        while (i >= 0){
            reversedStr += cleanStr[i]
            i--
        }
        println("input : $cleanStr")
        println("result : $reversedStr")
        return (cleanStr == reversedStr)
    }
}
