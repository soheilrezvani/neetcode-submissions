class WordDictionary {

    val root = TrieNode()

    fun addWord(word: String) {
        var curr = root
        for (c in word){
            val i = c - 'a'
            if (curr.children[i] == null){
                curr.children[i] = TrieNode()
            }
            curr = curr.children[i]!!
        }
        curr.isEnd = true
    }

    fun search(word: String): Boolean {
        return searchInNode(word,0,root)
    }


    private fun searchInNode(word: String, index: Int, node: TrieNode?) : Boolean {
        var curr = node
        for (i in index until word.length){
            if (curr == null) return false
            val char = word[i]

            if (char == '.'){
                for (child in curr.children){
                    if (child != null && searchInNode(word, i+1, child))
                    {
                        return true
                    }
                }
                 return false
            }else {
                val i = char - 'a'
                curr = curr.children[i]
            }
        }
        return curr != null && curr.isEnd
    }


}
class TrieNode {
    val children = Array<TrieNode?>(26){null}
    var isEnd = false
}


