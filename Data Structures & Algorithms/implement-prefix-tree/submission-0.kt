class PrefixTree {

    private val root = TrieNode()

    fun insert(word: String) {
        var curr = root

        for (c in word){
            val i = c - 'a'

            if (curr.children[i] == null)
                curr.children[i] = TrieNode()

            curr = curr.children[i]!!
        }

        curr.endOfWord = true

    }

    fun search(word: String): Boolean {
        var curr = root
        for (c in word){
            val i = c - 'a'
            if (curr.children[i] == null)
                return false

            curr = curr.children[i]!!
        }
        return curr.endOfWord
    }

    fun startsWith(prefix: String): Boolean {
        var curr = root

        for (c in prefix){
            val i = c - 'a'
            if (curr.children[i] == null)
                return false

            curr = curr.children[i]!!
        }
        return true

    }
}

class TrieNode {
    val children = Array<TrieNode?>(26){null}
    var endOfWord = false
}
