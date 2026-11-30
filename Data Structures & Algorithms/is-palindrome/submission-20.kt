class Solution {
    fun isPalindrome(str: String): Boolean {
       val cleanedStr = str.filter{ it.isLetterOrDigit()}.lowercase()
       var reversedStr = ""
       var cleanedStrLength = cleanedStr.length -1
       while(cleanedStrLength >= 0){
        reversedStr += cleanedStr[cleanedStrLength]
        cleanedStrLength--
       }
       return (reversedStr == cleanedStr)
    }
}
