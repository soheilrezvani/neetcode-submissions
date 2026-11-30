/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isSubtree(root: TreeNode?, subRoot: TreeNode?): Boolean {
        if (subRoot == null) return true

        if (root == null) return false

        if (isSameRoot(root , subRoot)) return true

        return isSubtree(root.left , subRoot) ||                    isSubtree(root.right,subRoot)
    }

    fun isSameRoot(p: TreeNode?, q: TreeNode?): Boolean{

        if (p == null && q == null) return true

        if (p == null || q == null || p.`val` != q.`val`) return false

        return isSameRoot(p.left, q.left) && isSameRoot(p.right,q.right)
    }
}
