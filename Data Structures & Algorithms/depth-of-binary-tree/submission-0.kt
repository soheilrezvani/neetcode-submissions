/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun maxDepth(root: TreeNode?): Int {
        // recursive solution
    // if (root == null) return 0
    // return 1 + maxOf(maxDepth(root.left), maxDepth(root.right))
    
    if (root == null) return 0
    val queue = ArrayDeque<TreeNode>().apply{add(root)}
    var depth = 0

    while(queue.isNotEmpty()){
        repeat(queue.size){
            val node = queue.removeFirst()
            node.left?.let{queue.add(it)}
            node.right?.let{queue.add(it)}
        }
        depth++
    }
    return depth

    }
}
 
