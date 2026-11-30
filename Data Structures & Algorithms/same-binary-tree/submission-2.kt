/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isSameTree(p: TreeNode?, q: TreeNode?): Boolean {
        // if (p == null && q == null) return true
        // if (p == null || q == null) return false
        // if (p.`val` != q.`val` ) return false
        // return isSameTree(p.left , q.left) && (isSameTree(q.right,   q.right))
        val queue = ArrayDeque<Pair<TreeNode?,TreeNode?>>()
        queue.add(p to q)
        
        while (queue.isNotEmpty()){
            val (a,b) = queue.removeFirst()
            if (a == null && b == null) continue
            if (a == null || b == null) return false

            if (a.`val` != b.`val`) return false

            queue.add(a.left to b.left)
            queue.add(a.right to b.right)
        }
        return true
    }
}
