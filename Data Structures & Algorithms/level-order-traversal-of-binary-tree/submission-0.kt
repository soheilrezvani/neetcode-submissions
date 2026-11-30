/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun levelOrder(root: TreeNode?): List<List<Int>> {
        val result = mutableListOf<List<Int>>()
        if (root == null) return result

        val queue = ArrayDeque<TreeNode>()
        queue.offer(root)

        while (queue.isNotEmpty()){
            var levelSize = queue.size
            val currentLevel = mutableListOf<Int>()

            for (i in 0 until levelSize){
                var node = queue.poll()
                currentLevel.add(node.`val`)

                node.left?.let { queue.offer(it) }
                node.right?.let { queue.offer(it) }
            }
            result.add(currentLevel)
        }
       return result
    }
}
